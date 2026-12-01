package com.example.ict602_individual_project_amsyar_cdcs2515a;

import java.math.BigDecimal;

public final class Bill {
    public static final long UNSAVED_ID = -1;

    private final long id;
    private final int month;
    private final int usage;
    private final int rebate;
    private final BigDecimal totalCharges;
    private final BigDecimal finalCost;

    Bill(long id, int month, int usage, int rebate, BigDecimal totalCharges, BigDecimal finalCost) {
        this.id = id;
        this.month = month;
        this.usage = usage;
        this.rebate = rebate;
        this.totalCharges = totalCharges;
        this.finalCost = finalCost;
    }

    public static Bill calculate(BillInputs.Values values) {
        BillCalculator.Result result = BillCalculator.calculate(values.usage, values.rebate);
        return new Bill(UNSAVED_ID, values.month, values.usage, values.rebate,
                result.getTotalCharges(), result.getFinalCost());
    }

    public static boolean updateReplacesAnotherBill(long id, Bill savedForMonth) {
        return savedForMonth != null && savedForMonth.getId() != id;
    }

    public long getId() {
        return id;
    }

    public int getMonth() {
        return month;
    }

    public int getUsage() {
        return usage;
    }

    public int getRebate() {
        return rebate;
    }

    public BigDecimal getTotalCharges() {
        return totalCharges;
    }

    public BigDecimal getFinalCost() {
        return finalCost;
    }
}
