package com.example.ict602_individual_project_amsyar_cdcs2515a;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class MonthsTest {
    @Test
    public void januaryDate_isMonthOne() {
        assertEquals(1, Months.monthOf(new GregorianCalendar(2026, Calendar.JANUARY, 31)));
    }

    @Test
    public void decemberDate_isMonthTwelve() {
        assertEquals(12, Months.monthOf(new GregorianCalendar(2026, Calendar.DECEMBER, 1)));
    }

    @Test
    public void monthAndDropdownPosition_roundTrip() {
        assertEquals(0, Months.toPosition(1));
        assertEquals(11, Months.toPosition(12));
        assertEquals(3, Months.fromPosition(Months.toPosition(3)));
    }
}
