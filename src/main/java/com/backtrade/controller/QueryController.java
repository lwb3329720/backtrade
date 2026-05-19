package com.backtrade.controller;

import com.backtrade.dto.ApiResponse;
import com.backtrade.data.MemoryDataStore;
import com.backtrade.model.DailyPosition;
import com.backtrade.model.PortfolioMetrics;
import com.backtrade.model.Position;
import com.backtrade.model.Trade;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Tag(name = "查询接口", description = "组合持仓、交易、指标查询")
@RestController
@RequestMapping("/api/portfolios/{portfolioId}")
public class QueryController {
    @Autowired
    private MemoryDataStore dataStore;

    @Operation(summary = "查询当前持仓")
    @GetMapping("/positions")
    public ApiResponse<List<Position>> positions(@Parameter(description = "组合ID") @PathVariable Long portfolioId) {
        return ApiResponse.success(new ArrayList<>(dataStore.getPositionsByPortfolio(portfolioId)));
    }

    @Operation(summary = "查询全部成交")
    @GetMapping("/trades")
    public ApiResponse<List<Trade>> trades(@Parameter(description = "组合ID") @PathVariable Long portfolioId) {
        return ApiResponse.success(dataStore.getTradesByPortfolio(portfolioId));
    }

    @Operation(summary = "查询净值指标")
    @GetMapping("/metrics")
    public ApiResponse<List<PortfolioMetrics>> metrics(@Parameter(description = "组合ID") @PathVariable Long portfolioId) {
        return ApiResponse.success(dataStore.getMetricsByPortfolio(portfolioId));
    }

    @Operation(summary = "查询每日持仓快照")
    @GetMapping("/daily-positions")
    public ApiResponse<List<DailyPosition>> dailyPositions(
            @Parameter(description = "组合ID") @PathVariable Long portfolioId,
            @Parameter(description = "日期，格式 yyyy-MM-dd") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ApiResponse.success(dataStore.getDailyPositionsByPortfolioAndDate(portfolioId, date));
    }

    @Operation(summary = "查询每日成交")
    @GetMapping("/daily-trades")
    public ApiResponse<List<Trade>> dailyTrades(
            @Parameter(description = "组合ID") @PathVariable Long portfolioId,
            @Parameter(description = "日期，格式 yyyy-MM-dd") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ApiResponse.success(dataStore.getTradesByPortfolioAndDate(portfolioId, date));
    }
}
