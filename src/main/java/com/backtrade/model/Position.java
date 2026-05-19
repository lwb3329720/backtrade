package com.backtrade.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

@Schema(description = "持仓")
public class Position {
    public Position() {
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
    private LocalDate lastUpdateDate;
    private LocalDateTime createTime;

    public Position(Long portfolioId, String instrumentId, double quantity, double avgCost) {
        this.id = ID_GENERATOR.getAndIncrement();
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.quantity = quantity;
        this.avgCost = avgCost;
        this.marketValue = quantity * avgCost;
        this.accruedInterest = 0;
        this.realizedPnl = 0;
        this.lastUpdateDate = LocalDate.now();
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

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getAvgCost() {
        return avgCost;
    }

    public void setAvgCost(double avgCost) {
        this.avgCost = avgCost;
    }

    public double getMarketValue() {
        return marketValue;
    }

    public void setMarketValue(double marketValue) {
        this.marketValue = marketValue;
    }

    public double getAccruedInterest() {
        return accruedInterest;
    }

    public void setAccruedInterest(double accruedInterest) {
        this.accruedInterest = accruedInterest;
    }

    public double getRealizedPnl() {
        return realizedPnl;
    }

    public void setRealizedPnl(double realizedPnl) {
        this.realizedPnl = realizedPnl;
    }

    public LocalDate getLastUpdateDate() {
        return lastUpdateDate;
    }

    public void setLastUpdateDate(LocalDate lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }
}
