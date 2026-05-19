package com.backtrade.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Schema(description = "回测请求")
public class BacktestRequest {
    @Schema(description = "组合ID", example = "1")
    @NotNull
    private Long portfolioId;

    @Schema(description = "开始日期", example = "2024-01-01")
    @NotNull
    private LocalDate startDate;

    @Schema(description = "结束日期", example = "2024-12-31")
    @NotNull
    private LocalDate endDate;

    public Long getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(Long portfolioId) {
        this.portfolioId = portfolioId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
