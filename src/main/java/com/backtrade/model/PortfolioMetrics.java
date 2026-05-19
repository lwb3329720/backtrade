package com.backtrade.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicLong;

@Schema(description = "组合每日指标")
public class PortfolioMetrics {
    public PortfolioMetrics() {
    }

    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

    private Long id;
    private Long portfolioId;
    private LocalDate date;
    private double nav;
    private double totalValue;
    private double cash;
    private double positionValue;
    private double dailyReturn;
    private double cumulativeReturn;

    public PortfolioMetrics(Long portfolioId, LocalDate date, double nav, double totalValue,
                            double cash, double positionValue, double dailyReturn, double cumulativeReturn) {
        this.id = ID_GENERATOR.getAndIncrement();
        this.portfolioId = portfolioId;
        this.date = date;
        this.nav = nav;
        this.totalValue = totalValue;
        this.cash = cash;
        this.positionValue = positionValue;
        this.dailyReturn = dailyReturn;
        this.cumulativeReturn = cumulativeReturn;
    }

    public Long getId() {
        return id;
    }

    public Long getPortfolioId() {
        return portfolioId;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getNav() {
        return nav;
    }

    public double getTotalValue() {
        return totalValue;
    }

    public double getCash() {
        return cash;
    }

    public double getPositionValue() {
        return positionValue;
    }

    public double getDailyReturn() {
        return dailyReturn;
    }

    public double getCumulativeReturn() {
        return cumulativeReturn;
    }
}
