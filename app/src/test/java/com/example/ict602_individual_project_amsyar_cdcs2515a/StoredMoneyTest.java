package com.example.ict602_individual_project_amsyar_cdcs2515a;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import java.math.BigDecimal;

public class StoredMoneyTest {
    @Test
    public void amount_roundTripsExactly() {
        BigDecimal stored = StoredMoney.fromColumn(StoredMoney.toColumn(new BigDecimal("163.172")));
        assertEquals(new BigDecimal("163.172"), stored);
    }

    @Test
    public void halfSenAmount_isStoredUnrounded() {
        assertEquals("31.065", StoredMoney.toColumn(new BigDecimal("31.065")));
    }

    @Test
    public void largeAmount_isStoredWithoutExponent() {
        assertEquals("1000", StoredMoney.toColumn(new BigDecimal("1E+3")));
    }
}
