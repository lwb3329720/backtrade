package com.backtrade.model;

import com.backtrade.enums.TradeSide;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

@Schema(description = "成交记录")
public class Trade {
    public Trade() {
    }

    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

    private Long id;
    private Long portfolioId;
    private String instrumentId;
    private TradeSide side;
    private double quantity;
    private double price;
    private double amount;
    private double fee;
    private LocalDate tradeDate;
    private LocalDateTime createTime;

    public Trade(Long portfolioId, String instrumentId, TradeSide side, double quantity, double price, double amount, double fee, LocalDate tradeDate) {
        this.id = ID_GENERATOR.getAndIncrement();
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.side = side;
        this.quantity = quantity;
        this.price = price;
        this.amount = amount;
        this.fee = fee;
        this.tradeDate = tradeDate;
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

    public TradeSide getSide() {
        return side;
    }

    public double getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getAmount() {
        return amount;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public LocalDate getTradeDate() {
        return tradeDate;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }
}
