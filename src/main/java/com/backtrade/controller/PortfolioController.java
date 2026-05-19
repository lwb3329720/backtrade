package com.backtrade.controller;

import com.backtrade.dto.ApiResponse;
import com.backtrade.dto.CreatePortfolioRequest;
import com.backtrade.model.Portfolio;
import com.backtrade.service.PortfolioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Tag(name = "组合管理", description = "投资组合管理接口")
@RestController
@RequestMapping("/api/portfolios")
public class PortfolioController {
    @Autowired
    private PortfolioService portfolioService;

    @Operation(summary = "创建组合")
    @PostMapping
    public ApiResponse<Portfolio> create(@RequestBody @Valid CreatePortfolioRequest request) {
        Portfolio portfolio = portfolioService.createPortfolio(request.getName(), request.getInitialCash());
        return ApiResponse.success(portfolio);
    }

    @Operation(summary = "查询组合")
    @GetMapping("/{id}")
    public ApiResponse<Portfolio> get(@Parameter(description = "组合ID") @PathVariable Long id) {
        Portfolio portfolio = portfolioService.getPortfolio(id);
        if (portfolio == null) {
            return ApiResponse.error("组合不存在");
        }
        return ApiResponse.success(portfolio);
    }
}
