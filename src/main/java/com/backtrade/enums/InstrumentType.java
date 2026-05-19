package com.backtrade.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "标的类型")
public enum InstrumentType {
    BOND, REPO, DEPOSIT
}
