package com.example.ict602_individual_project_amsyar_cdcs2515a;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import java.math.BigDecimal;

public class MoneyFormatterTest {
    @Test
    public void exactHalf_roundsUp() {
        assertEquals("RM 31.07", MoneyFormatter.format(new BigDecimal("31.065")));
    }

    @Test
    public void belowHalf_roundsDown() {
        assertEquals("RM 163.17", MoneyFormatter.format(new BigDecimal("163.172")));
    }

    @Test
    public void padsToTwoDecimalPlaces() {
        assertEquals("RM 32.70", MoneyFormatter.format(new BigDecimal("32.7")));
        assertEquals("RM 0.00", MoneyFormatter.format(BigDecimal.ZERO));
    }

    @Test
    public void smallAmount_keepsLeadingZero() {
        assertEquals("RM 0.22", MoneyFormatter.format(new BigDecimal("0.218")));
    }

    @Test
    public void formatsAFinalCostFromTheCalculator() {
        assertEquals("RM 31.07", MoneyFormatter.format(BillCalculator.calculate(150, 5).getFinalCost()));
    }
}
