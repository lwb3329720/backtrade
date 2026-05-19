package com.backtrade.controller;

import com.backtrade.dto.ApiResponse;
import com.backtrade.dto.OrderRequest;
import com.backtrade.model.Trade;
import com.backtrade.service.TradeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@Tag(name = "交易下单", description = "下单交易接口")
@RestController
@RequestMapping("/api/trades")
public class TradeController {
    @Autowired
    private TradeService tradeService;

    @Operation(summary = "下单", description = "买入或卖出标的，支持传入手续费")
    @PostMapping
    public ApiResponse<Trade> placeOrder(@RequestBody @Valid OrderRequest request) {
        Trade trade = tradeService.placeOrder(
                request.getPortfolioId(),
                request.getInstrumentId(),
                request.getSide(),
                request.getQuantity(),
                request.getPrice(),
                request.getFee(),
                request.getTradeDate()
        );
        return ApiResponse.success(trade);
    }
}
