package com.backtrade.model;

import com.backtrade.enums.InstrumentType;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "存款")
public class Deposit extends Instrument {
    public Deposit() {
    }

    private double interestRate;
    private int termDays; // 0 表示活期

    public Deposit(String id, String name, double interestRate, int termDays, LocalDate maturityDate) {
        setId(id);
        setName(name);
        setType(InstrumentType.DEPOSIT);
        setMaturityDate(maturityDate);
        this.interestRate = interestRate;
        this.termDays = termDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getTermDays() {
        return termDays;
    }

    public void setTermDays(int termDays) {
        this.termDays = termDays;
    }
}
