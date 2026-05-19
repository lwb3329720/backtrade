package com.backtrade.model;

import com.backtrade.enums.InstrumentType;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "回购")
public class Repo extends Instrument {
    public Repo() {
    }

    private double repoRate;
    private int termDays;
    private double faceValue;

    public Repo(String id, String name, double repoRate, int termDays, LocalDate maturityDate) {
        setId(id);
        setName(name);
        setType(InstrumentType.REPO);
        setMaturityDate(maturityDate);
        this.repoRate = repoRate;
        this.termDays = termDays;
        this.faceValue = 100.0;
    }

    public double getRepoRate() {
        return repoRate;
    }

    public void setRepoRate(double repoRate) {
        this.repoRate = repoRate;
    }

    public int getTermDays() {
        return termDays;
    }

    public void setTermDays(int termDays) {
        this.termDays = termDays;
    }

    public double getFaceValue() {
        return faceValue;
    }

    public void setFaceValue(double faceValue) {
        this.faceValue = faceValue;
    }
}
