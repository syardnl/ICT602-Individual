package com.example.ict602_individual_project_amsyar_cdcs2515a;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class MoneyFormatter {
    private MoneyFormatter() {
    }

    public static String format(BigDecimal amountRm) {
        return "RM " + amountRm.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }
}
