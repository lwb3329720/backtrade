package com.backtrade.controller;

import com.backtrade.dto.ApiResponse;
import com.backtrade.data.MemoryDataStore;
import com.backtrade.model.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@Tag(name = "标的管理", description = "债券、回购、存款等标的管理接口")
@RestController
@RequestMapping("/api/instruments")
public class InstrumentController {
    @Autowired
    private MemoryDataStore dataStore;

    @Operation(summary = "新增债券")
    @PostMapping("/bond")
    public ApiResponse<Bond> addBond(@RequestBody Bond bond) {
        dataStore.addInstrument(bond);
        return ApiResponse.success(bond);
    }

    @Operation(summary = "新增回购")
    @PostMapping("/repo")
    public ApiResponse<Repo> addRepo(@RequestBody Repo repo) {
        dataStore.addInstrument(repo);
        return ApiResponse.success(repo);
    }

    @Operation(summary = "新增存款")
    @PostMapping("/deposit")
    public ApiResponse<Deposit> addDeposit(@RequestBody Deposit deposit) {
        dataStore.addInstrument(deposit);
        return ApiResponse.success(deposit);
    }

    @Operation(summary = "查询全部标的")
    @GetMapping
    public ApiResponse<Collection<Instrument>> list() {
        return ApiResponse.success(dataStore.getAllInstruments());
    }
}
