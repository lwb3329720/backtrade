package com.backtrade.service;

import com.backtrade.data.MemoryDataStore;
import com.backtrade.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.ArrayList;

@Service
public class NavService {
    @Autowired
    private MemoryDataStore dataStore;

    public PortfolioMetrics calculateMetrics(Long portfolioId, LocalDate date) {
        Portfolio portfolio = dataStore.getPortfolio(portfolioId);
        List<Position> positions = new java.util.ArrayList<>(dataStore.getPositionsByPortfolio(portfolioId));

        double positionValue = 0.0;
        for (Position pos : positions) {
            Instrument ins = dataStore.getInstrument(pos.getInstrumentId());
            double mv = calculateMarketValue(pos, ins, date);
            pos.setMarketValue(mv);
            dataStore.savePosition(pos);
            positionValue += mv;
        }

        double totalValue = portfolio.getCash() + positionValue;
        double nav = totalValue / portfolio.getInitialCash();

        portfolio.setTotalValue(totalValue);
        portfolio.setNav(nav);
        dataStore.savePortfolio(portfolio);

        List<PortfolioMetrics> history = dataStore.getMetricsByPortfolio(portfolioId);
        double dailyReturn = 0.0;
        double cumulativeReturn = nav - 1.0;
        if (!history.isEmpty()) {
            PortfolioMetrics last = history.get(history.size() - 1);
            dailyReturn = (nav - last.getNav()) / last.getNav();
        }

        PortfolioMetrics metrics = new PortfolioMetrics(
                portfolioId, date, nav, totalValue, portfolio.getCash(),
                positionValue, dailyReturn, cumulativeReturn);
        dataStore.addMetrics(metrics);

        // 保存每日持仓快照
        saveDailyPositions(positions, portfolioId, date);

        return metrics;
    }

    private void saveDailyPositions(List<Position> positions, Long portfolioId, LocalDate date) {
        for (Position pos : positions) {
            DailyPosition snapshot = new DailyPosition(
                    portfolioId,
                    pos.getInstrumentId(),
                    pos.getQuantity(),
                    pos.getAvgCost(),
                    pos.getMarketValue(),
                    pos.getAccruedInterest(),
                    pos.getRealizedPnl(),
                    date
            );
            dataStore.addDailyPosition(snapshot);
        }
    }

    private double calculateMarketValue(Position pos, Instrument ins, LocalDate date) {
        if (pos.getQuantity() == 0 || ins == null) {
            return 0.0;
        }

        if (ins instanceof Bond) {
            Bond bond = (Bond) ins;
            return pos.getQuantity() * bond.getFullPrice();
        } else if (ins instanceof Repo) {
            Repo repo = (Repo) ins;
            if (!date.isBefore(repo.getMaturityDate())) {
                return 0.0;
            }
            long days = ChronoUnit.DAYS.between(pos.getLastUpdateDate(), date);
            if (days < 0) days = 0;
            double principal = pos.getQuantity();
            double interest = principal * (repo.getRepoRate() / 100.0) * days / 365.0;
            return principal + interest;
        } else if (ins instanceof Deposit) {
            Deposit deposit = (Deposit) ins;
            if (deposit.getMaturityDate() != null && !date.isBefore(deposit.getMaturityDate())) {
                return 0.0;
            }
            long days = ChronoUnit.DAYS.between(pos.getLastUpdateDate(), date);
            if (days < 0) days = 0;
            double principal = pos.getQuantity();
            double interest = principal * (deposit.getInterestRate() / 100.0) * days / 365.0;
            return principal + interest;
        }

        return 0.0;
    }
}
