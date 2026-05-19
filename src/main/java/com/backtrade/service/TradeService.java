package com.backtrade.service;

import com.backtrade.data.MemoryDataStore;
import com.backtrade.enums.TradeSide;
import com.backtrade.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class TradeService {
    @Autowired
    private MemoryDataStore dataStore;

    public Trade placeOrder(Long portfolioId, String instrumentId, TradeSide side,
                            double quantity, double price, double fee, LocalDate tradeDate) {
        Portfolio portfolio = dataStore.getPortfolio(portfolioId);
        if (portfolio == null) {
            throw new IllegalArgumentException("组合不存在: " + portfolioId);
        }

        Instrument instrument = dataStore.getInstrument(instrumentId);
        if (instrument == null) {
            throw new IllegalArgumentException("标的不存在: " + instrumentId);
        }

        double amount = quantity * price;
        double totalCost = amount + fee;

        if (side == TradeSide.BUY) {
            if (portfolio.getCash() < totalCost) {
                throw new IllegalStateException(
                        "现金不足，当前现金: " + portfolio.getCash() + "，需要: " + totalCost + " (含手续费: " + fee + ")");
            }
        } else {
            Position position = dataStore.getPosition(portfolioId, instrumentId);
            if (position == null || position.getQuantity() < quantity) {
                throw new IllegalStateException(
                        "持仓不足，当前持仓: " + (position == null ? 0 : position.getQuantity()));
            }
        }

        Trade trade = new Trade(portfolioId, instrumentId, side, quantity, price, amount, fee, tradeDate);
        dataStore.addTrade(trade);

        // 更新现金（买入时扣除成交金额+手续费；卖出时增加成交金额-手续费）
        if (side == TradeSide.BUY) {
            portfolio.setCash(portfolio.getCash() - totalCost);
        } else {
            portfolio.setCash(portfolio.getCash() + amount - fee);
        }
        dataStore.savePortfolio(portfolio);

        // 更新持仓
        updatePosition(portfolioId, instrumentId, side, quantity, price, tradeDate);

        return trade;
    }

    private void updatePosition(Long portfolioId, String instrumentId, TradeSide side,
                                double quantity, double price, LocalDate tradeDate) {
        Position position = dataStore.getPosition(portfolioId, instrumentId);
        if (position == null) {
            if (side == TradeSide.SELL) {
                throw new IllegalStateException("无持仓却尝试卖出: " + instrumentId);
            }
            position = new Position(portfolioId, instrumentId, quantity, price);
            position.setLastUpdateDate(tradeDate);
            dataStore.savePosition(position);
        } else {
            if (side == TradeSide.BUY) {
                double totalCost = position.getAvgCost() * position.getQuantity() + price * quantity;
                double totalQty = position.getQuantity() + quantity;
                position.setAvgCost(totalCost / totalQty);
                position.setQuantity(totalQty);
            } else {
                double sellCost = position.getAvgCost() * quantity;
                double sellAmount = price * quantity;
                position.setRealizedPnl(position.getRealizedPnl() + (sellAmount - sellCost));
                position.setQuantity(position.getQuantity() - quantity);
                if (position.getQuantity() <= 0) {
                    position.setQuantity(0);
                    position.setMarketValue(0);
                }
            }
            position.setLastUpdateDate(tradeDate);
            dataStore.savePosition(position);
        }
    }
}
