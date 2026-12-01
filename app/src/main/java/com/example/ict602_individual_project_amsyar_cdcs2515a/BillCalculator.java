package com.example.ict602_individual_project_amsyar_cdcs2515a;

import java.math.BigDecimal;

public final class BillCalculator {
    private static final int[] BLOCK_UPPER_KWH = {200, 300, 600, 1000};

    private static final BigDecimal[] BLOCK_RATE_RM = {
            new BigDecimal("0.218"),
            new BigDecimal("0.334"),
            new BigDecimal("0.516"),
            new BigDecimal("0.546"),
    };

    private BillCalculator() {
    }

    public static final int MIN_USAGE_KWH = 1;
    public static final int MAX_USAGE_KWH = 1000;
    public static final int MIN_REBATE_PERCENT = 0;
    public static final int MAX_REBATE_PERCENT = 5;

    public static Result calculate(int usage, int rebate) {
        if (usage < MIN_USAGE_KWH || usage > MAX_USAGE_KWH) {
            throw new IllegalArgumentException("Usage must be 1–1000 kWh, was " + usage);
        }
        if (rebate < MIN_REBATE_PERCENT || rebate > MAX_REBATE_PERCENT) {
            throw new IllegalArgumentException("Rebate must be 0–5%, was " + rebate);
        }
        BigDecimal totalCharges = BigDecimal.ZERO;
        int blockLower = 0;
        for (int i = 0; i < BLOCK_UPPER_KWH.length && usage > blockLower; i++) {
            int kWhInBlock = Math.min(usage, BLOCK_UPPER_KWH[i]) - blockLower;
            totalCharges = totalCharges.add(BigDecimal.valueOf(kWhInBlock).multiply(BLOCK_RATE_RM[i]));
            blockLower = BLOCK_UPPER_KWH[i];
        }
        BigDecimal rebateAmount = totalCharges.multiply(BigDecimal.valueOf(rebate)).movePointLeft(2);
        BigDecimal finalCost = totalCharges.subtract(rebateAmount);
        return new Result(totalCharges, finalCost);
    }

    public static final class Result {
        private final BigDecimal totalCharges;
        private final BigDecimal finalCost;

        Result(BigDecimal totalCharges, BigDecimal finalCost) {
            this.totalCharges = totalCharges;
            this.finalCost = finalCost;
        }

        public BigDecimal getTotalCharges() {
            return totalCharges;
        }

        public BigDecimal getFinalCost() {
            return finalCost;
        }
    }
}
