package com.example.ict602_individual_project_amsyar_cdcs2515a;

import java.math.BigDecimal;

public final class StoredMoney {
    private StoredMoney() {
    }

    public static String toColumn(BigDecimal amountRm) {
        return amountRm.toPlainString();
    }

    public static BigDecimal fromColumn(String column) {
        return new BigDecimal(column);
    }
}
