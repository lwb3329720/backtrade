package com.backtrade.engine;

import com.backtrade.data.MemoryDataStore;
import com.backtrade.enums.TradeSide;
import com.backtrade.model.*;
import com.backtrade.service.NavService;
import com.backtrade.service.TradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
public class BacktestEngine {
    @Autowired
    private MemoryDataStore dataStore;
    @Autowired
    private TradeService tradeService;
    @Autowired
    private NavService navService;

    public void run(Long portfolioId, LocalDate startDate, LocalDate endDate) {
        long days = ChronoUnit.DAYS.between(startDate, endDate);
        for (int i = 0; i <= days; i++) {
            LocalDate date = startDate.plusDays(i);
            // 简单跳过周末（实际生产应使用交易日历）
            if (date.getDayOfWeek().getValue() > 5) {
                continue;
            }

            // 1. 处理回购、定期存款等到期结算
            processMaturity(portfolioId, date);

            // 2. （扩展点）策略信号生成与调仓
            // 例如：if (shouldRebalance(date)) { placeOrder(...); }

            // 3. 计算当日净值与组合指标
            navService.calculateMetrics(portfolioId, date);
        }
    }

    public Trade placeOrder(Long portfolioId, String instrumentId, TradeSide side,
                            double quantity, double price, LocalDate date) {
        return tradeService.placeOrder(portfolioId, instrumentId, side, quantity, price, 0.0, date);
    }

    private void processMaturity(Long portfolioId, LocalDate date) {
        List<Position> positions = new ArrayList<>(dataStore.getPositionsByPortfolio(portfolioId));
        for (Position pos : positions) {
            if (pos.getQuantity() <= 0) {
                continue;
            }

            Instrument ins = dataStore.getInstrument(pos.getInstrumentId());
            if (ins == null) {
                continue;
            }

            if (ins instanceof Repo) {
                Repo repo = (Repo) ins;
                if (!date.isBefore(repo.getMaturityDate())) {
                    long holdDays = repo.getTermDays();
                    double principal = pos.getQuantity();
                    double interest = principal * (repo.getRepoRate() / 100.0) * holdDays / 365.0;
                    double totalBack = principal + interest;

                    Portfolio portfolio = dataStore.getPortfolio(portfolioId);
                    portfolio.setCash(portfolio.getCash() + totalBack);
                    dataStore.savePortfolio(portfolio);

                    Trade trade = new Trade(portfolioId, ins.getId(), TradeSide.SELL,
                            pos.getQuantity(), totalBack / pos.getQuantity(), totalBack, 0.0, date);
                    dataStore.addTrade(trade);

                    pos.setQuantity(0);
                    pos.setMarketValue(0);
                    pos.setRealizedPnl(pos.getRealizedPnl() + interest);
                    pos.setLastUpdateDate(date);
                    dataStore.savePosition(pos);
                }
            } else if (ins instanceof Deposit) {
                Deposit deposit = (Deposit) ins;
                if (deposit.getMaturityDate() != null && !date.isBefore(deposit.getMaturityDate())
                        && deposit.getTermDays() > 0) {
                    long holdDays = deposit.getTermDays();
                    double principal = pos.getQuantity();
                    double interest = principal * (deposit.getInterestRate() / 100.0) * holdDays / 365.0;
                    double totalBack = principal + interest;

                    Portfolio portfolio = dataStore.getPortfolio(portfolioId);
                    portfolio.setCash(portfolio.getCash() + totalBack);
                    dataStore.savePortfolio(portfolio);

                    Trade trade = new Trade(portfolioId, ins.getId(), TradeSide.SELL,
                            pos.getQuantity(), totalBack / pos.getQuantity(), totalBack, 0.0, date);
                    dataStore.addTrade(trade);

                    pos.setQuantity(0);
                    pos.setMarketValue(0);
                    pos.setRealizedPnl(pos.getRealizedPnl() + interest);
                    pos.setLastUpdateDate(date);
                    dataStore.savePosition(pos);
                }
            }
        }
    }
}
