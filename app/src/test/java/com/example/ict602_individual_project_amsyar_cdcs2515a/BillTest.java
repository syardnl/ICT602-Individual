package com.example.ict602_individual_project_amsyar_cdcs2515a;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.math.BigDecimal;

public class BillTest {
    @Test
    public void calculatedBill_keepsInputsAndUnroundedResults() {
        Bill bill = Bill.calculate(new BillInputs.Values(3, 150, 5));

        assertEquals(3, bill.getMonth());
        assertEquals(150, bill.getUsage());
        assertEquals(5, bill.getRebate());
        assertEquals(0, new BigDecimal("32.70").compareTo(bill.getTotalCharges()));
        assertEquals(0, new BigDecimal("31.065").compareTo(bill.getFinalCost()));
    }

    @Test
    public void updatingIntoAnEmptyMonth_replacesNoOtherBill() {
        assertFalse(Bill.updateReplacesAnotherBill(7, null));
    }

    @Test
    public void updatingWithinItsOwnMonth_replacesNoOtherBill() {
        Bill itself = new Bill(7, 3, 150, 5, new BigDecimal("32.70"), new BigDecimal("31.065"));

        assertFalse(Bill.updateReplacesAnotherBill(7, itself));
    }

    @Test
    public void updatingIntoAMonthHeldByAnotherBill_replacesThatBill() {
        Bill other = new Bill(9, 4, 250, 0, new BigDecimal("60.30"), new BigDecimal("60.30"));

        assertTrue(Bill.updateReplacesAnotherBill(7, other));
    }
}
