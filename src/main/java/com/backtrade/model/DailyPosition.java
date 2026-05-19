package com.backtrade.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

@Schema(description = "每日持仓快照")
public class DailyPosition {
    public DailyPosition() {
    }

    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

    private Long id;
    private Long portfolioId;
    private String instrumentId;
    private double quantity;
    private double avgCost;
    private double marketValue;
    private double accruedInterest;
    private double realizedPnl;
    private LocalDate date;
    private LocalDateTime createTime;

    public DailyPosition(Long portfolioId, String instrumentId, double quantity, double avgCost,
                         double marketValue, double accruedInterest, double realizedPnl, LocalDate date) {
        this.id = ID_GENERATOR.getAndIncrement();
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.quantity = quantity;
        this.avgCost = avgCost;
        this.marketValue = marketValue;
        this.accruedInterest = accruedInterest;
        this.realizedPnl = realizedPnl;
        this.date = date;
        this.createTime = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Long getPortfolioId() {
        return portfolioId;
    }

    public String getInstrumentId() {
        return instrumentId;
    }

    public double getQuantity() {
        return quantity;
    }

    public double getAvgCost() {
        return avgCost;
    }

    public double getMarketValue() {
        return marketValue;
    }

    public double getAccruedInterest() {
        return accruedInterest;
    }

    public double getRealizedPnl() {
        return realizedPnl;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }
}
