package com.backtrade.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;

@Schema(description = "创建组合请求")
public class CreatePortfolioRequest {
    @Schema(description = "组合名称", example = "测试组合")
    @NotBlank
    private String name;

    @Schema(description = "初始现金", example = "1000000")
    @Positive
    private double initialCash;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getInitialCash() {
        return initialCash;
    }

    public void setInitialCash(double initialCash) {
        this.initialCash = initialCash;
    }
}
