package com.backtrade.model;

import com.backtrade.enums.InstrumentType;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "债券")
public class Bond extends Instrument {
    public Bond() {
    }

    private double faceValue;
    private double couponRate;
    private double fullPrice;

    public Bond(String id, String name, double faceValue, double couponRate, LocalDate maturityDate, double fullPrice) {
        setId(id);
        setName(name);
        setType(InstrumentType.BOND);
        setMaturityDate(maturityDate);
        this.faceValue = faceValue;
        this.couponRate = couponRate;
        this.fullPrice = fullPrice;
    }

    public double getFaceValue() {
        return faceValue;
    }

    public void setFaceValue(double faceValue) {
        this.faceValue = faceValue;
    }

    public double getCouponRate() {
        return couponRate;
    }

    public void setCouponRate(double couponRate) {
        this.couponRate = couponRate;
    }

    public double getFullPrice() {
        return fullPrice;
    }

    public void setFullPrice(double fullPrice) {
        this.fullPrice = fullPrice;
    }
}
