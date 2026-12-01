package com.example.ict602_individual_project_amsyar_cdcs2515a;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class UsageValidatorTest {
    @Test
    public void blankUsage_isBlankError() {
        assertEquals(UsageValidator.Error.BLANK, UsageValidator.validate("").getError());
    }

    @Test
    public void usageInRange_isValidWithThatUsage() {
        UsageValidator.Result result = UsageValidator.validate("250");
        assertTrue(result.isValid());
        assertEquals(250, result.getUsage());
    }

    @Test
    public void rangeEdges_areValid() {
        assertEquals(1, UsageValidator.validate("1").getUsage());
        assertEquals(1000, UsageValidator.validate("1000").getUsage());
    }

    @Test
    public void belowOne_isOutOfRange() {
        assertEquals(UsageValidator.Error.OUT_OF_RANGE, UsageValidator.validate("0").getError());
    }

    @Test
    public void aboveOneThousand_isOutOfRange() {
        assertEquals(UsageValidator.Error.OUT_OF_RANGE, UsageValidator.validate("1001").getError());
    }

    @Test
    public void numberTooBigForAnInt_isOutOfRange() {
        assertEquals(UsageValidator.Error.OUT_OF_RANGE,
                UsageValidator.validate("99999999999").getError());
    }
}
