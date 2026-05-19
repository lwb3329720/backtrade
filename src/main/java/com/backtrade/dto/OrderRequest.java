package com.backtrade.dto;

import com.backtrade.enums.TradeSide;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.time.LocalDate;

@Schema(description = "下单请求")
public class OrderRequest {
    @Schema(description = "组合ID", example = "1")
    @NotNull
    private Long portfolioId;

    @Schema(description = "标的ID", example = "bond001")
    @NotBlank
    private String instrumentId;

    @Schema(description = "交易方向", example = "BUY")
    @NotNull
    private TradeSide side;

    @Schema(description = "数量", example = "100")
    @Positive
    private double quantity;

    @Schema(description = "价格", example = "98.5")
    @Positive
    private double price;

    @Schema(description = "手续费", example = "0")
    private double fee;

    @Schema(description = "交易日期", example = "2024-01-15")
    @NotNull
    private LocalDate tradeDate;

    public Long getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(Long portfolioId) {
        this.portfolioId = portfolioId;
    }

    public String getInstrumentId() {
        return instrumentId;
    }

    public void setInstrumentId(String instrumentId) {
        this.instrumentId = instrumentId;
    }

    public TradeSide getSide() {
        return side;
    }

    public void setSide(TradeSide side) {
        this.side = side;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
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

    public void setTradeDate(LocalDate tradeDate) {
        this.tradeDate = tradeDate;
    }
}
