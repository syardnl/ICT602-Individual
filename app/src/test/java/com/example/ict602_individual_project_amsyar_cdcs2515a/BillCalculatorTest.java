package com.example.ict602_individual_project_amsyar_cdcs2515a;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import java.math.BigDecimal;

public class BillCalculatorTest {
    private static void assertMoney(String expected, BigDecimal actual) {
        assertEquals("expected " + expected + " but was " + actual,
                0, new BigDecimal(expected).compareTo(actual));
    }

    private static BigDecimal totalChargesFor(int usage) {
        return BillCalculator.calculate(usage, 0).getTotalCharges();
    }

    @Test
    public void totalCharges_for150kWh_is32_70() {
        assertMoney("32.70", totalChargesFor(150));
    }

    @Test
    public void totalCharges_matchTheBriefsOtherSamples() {
        assertMoney("60.30", totalChargesFor(250));
        assertMoney("163.172", totalChargesFor(467));
        assertMoney("206.516", totalChargesFor(551));
        assertMoney("25.07", totalChargesFor(115));
    }

    @Test
    public void totalCharges_atEachBlockEdge() {
        assertMoney("0.218", totalChargesFor(1));
        assertMoney("43.60", totalChargesFor(200));
        assertMoney("43.934", totalChargesFor(201));
        assertMoney("77.00", totalChargesFor(300));
        assertMoney("77.516", totalChargesFor(301));
        assertMoney("231.80", totalChargesFor(600));
        assertMoney("232.346", totalChargesFor(601));
        assertMoney("450.20", totalChargesFor(1000));
    }

    @Test
    public void finalCost_withZeroRebate_equalsTotalCharges() {
        BillCalculator.Result result = BillCalculator.calculate(467, 0);
        assertMoney("163.172", result.getFinalCost());
    }

    @Test
    public void finalCost_for150kWhAt5PercentRebate_isExactly31_065() {
        assertMoney("31.065", BillCalculator.calculate(150, 5).getFinalCost());
    }

    @Test(expected = IllegalArgumentException.class)
    public void usageOf0_isRejected() {
        BillCalculator.calculate(0, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void usageOf1001_isRejected() {
        BillCalculator.calculate(1001, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rebateOfMinus1_isRejected() {
        BillCalculator.calculate(150, -1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rebateOf6_isRejected() {
        BillCalculator.calculate(150, 6);
    }
}
