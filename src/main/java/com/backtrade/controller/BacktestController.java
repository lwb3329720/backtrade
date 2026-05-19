package com.backtrade.controller;

import com.backtrade.dto.ApiResponse;
import com.backtrade.dto.BacktestRequest;
import com.backtrade.engine.BacktestEngine;
import com.backtrade.data.MemoryDataStore;
import com.backtrade.model.Portfolio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@Tag(name = "回测引擎", description = "回测相关接口")
@RestController
@RequestMapping("/api/backtest")
public class BacktestController {
    @Autowired
    private BacktestEngine engine;
    @Autowired
    private MemoryDataStore dataStore;

    @Operation(summary = "运行回测", description = "对指定组合在日期范围内运行回测")
    @PostMapping("/run")
    public ApiResponse<Portfolio> run(@RequestBody @Valid BacktestRequest request) {
        engine.run(request.getPortfolioId(), request.getStartDate(), request.getEndDate());
        Portfolio portfolio = dataStore.getPortfolio(request.getPortfolioId());
        if (portfolio == null) {
            return ApiResponse.error("组合不存在");
        }
        return ApiResponse.success(portfolio);
    }
}
