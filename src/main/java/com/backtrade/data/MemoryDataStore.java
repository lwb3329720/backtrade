package com.backtrade.data;

import com.backtrade.model.*;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
public class MemoryDataStore {
    // 组合表
    private final Map<Long, Portfolio> portfolioTable = new ConcurrentHashMap<>();
    // 持仓表: key = portfolioId_instrumentId
    private final Map<String, Position> positionTable = new ConcurrentHashMap<>();
    // 成交表
    private final List<Trade> tradeTable = Collections.synchronizedList(new ArrayList<>());
    // 组合指标表
    private final List<PortfolioMetrics> metricsTable = Collections.synchronizedList(new ArrayList<>());
    // 每日持仓快照表
    private final List<DailyPosition> dailyPositionTable = Collections.synchronizedList(new ArrayList<>());
    // 标的池
    private final Map<String, Instrument> instrumentPool = new ConcurrentHashMap<>();

    private String posKey(Long portfolioId, String instrumentId) {
        return portfolioId + "_" + instrumentId;
    }

    public void savePortfolio(Portfolio portfolio) {
        portfolioTable.put(portfolio.getId(), portfolio);
    }

    public Portfolio getPortfolio(Long id) {
        return portfolioTable.get(id);
    }

    public void savePosition(Position position) {
        positionTable.put(posKey(position.getPortfolioId(), position.getInstrumentId()), position);
    }

    public Position getPosition(Long portfolioId, String instrumentId) {
        return positionTable.get(posKey(portfolioId, instrumentId));
    }

    public Collection<Position> getPositionsByPortfolio(Long portfolioId) {
        return positionTable.values().stream()
                .filter(p -> p.getPortfolioId().equals(portfolioId))
                .collect(Collectors.toList());
    }

    public void addTrade(Trade trade) {
        tradeTable.add(trade);
    }

    public List<Trade> getTradesByPortfolio(Long portfolioId) {
        return tradeTable.stream()
                .filter(t -> t.getPortfolioId().equals(portfolioId))
                .collect(Collectors.toList());
    }

    public List<Trade> getTradesByPortfolioAndDate(Long portfolioId, LocalDate date) {
        return tradeTable.stream()
                .filter(t -> t.getPortfolioId().equals(portfolioId) && t.getTradeDate().equals(date))
                .collect(Collectors.toList());
    }

    public void addMetrics(PortfolioMetrics metrics) {
        metricsTable.add(metrics);
    }

    public List<PortfolioMetrics> getMetricsByPortfolio(Long portfolioId) {
        return metricsTable.stream()
                .filter(m -> m.getPortfolioId().equals(portfolioId))
                .collect(Collectors.toList());
    }

    public void addDailyPosition(DailyPosition dailyPosition) {
        dailyPositionTable.add(dailyPosition);
    }

    public List<DailyPosition> getDailyPositionsByPortfolioAndDate(Long portfolioId, LocalDate date) {
        return dailyPositionTable.stream()
                .filter(dp -> dp.getPortfolioId().equals(portfolioId) && dp.getDate().equals(date))
                .collect(Collectors.toList());
    }

    public void addInstrument(Instrument instrument) {
        instrumentPool.put(instrument.getId(), instrument);
    }

    public Instrument getInstrument(String id) {
        return instrumentPool.get(id);
    }

    public Collection<Instrument> getAllInstruments() {
        return instrumentPool.values();
    }
}
