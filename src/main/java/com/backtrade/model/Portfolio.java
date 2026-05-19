package com.backtrade.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

@Schema(description = "投资组合")
public class Portfolio {
    public Portfolio() {
    }

    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

    private Long id;
    private String name;
    private double initialCash;
    private double cash;
    private double totalValue;
    private double nav;
    private LocalDateTime createTime;

    public Portfolio(String name, double initialCash) {
        this.id = ID_GENERATOR.getAndIncrement();
        this.name = name;
        this.initialCash = initialCash;
        this.cash = initialCash;
        this.totalValue = initialCash;
        this.nav = 1.0;
        this.createTime = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getInitialCash() {
        return initialCash;
    }

    public double getCash() {
        return cash;
    }

    public void setCash(double cash) {
        this.cash = cash;
    }

    public double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(double totalValue) {
        this.totalValue = totalValue;
    }

    public double getNav() {
        return nav;
    }

    public void setNav(double nav) {
        this.nav = nav;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }
}
