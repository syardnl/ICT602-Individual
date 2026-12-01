package com.example.ict602_individual_project_amsyar_cdcs2515a;

public final class UsageValidator {
    public enum Error {
        BLANK,
        OUT_OF_RANGE
    }

    private UsageValidator() {
    }

    public static Result validate(String usageText) {
        String text = usageText == null ? "" : usageText.trim();
        if (text.isEmpty()) {
            return new Result(Error.BLANK, 0);
        }
        int usage;
        try {
            usage = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return new Result(Error.OUT_OF_RANGE, 0);
        }
        if (usage < BillCalculator.MIN_USAGE_KWH || usage > BillCalculator.MAX_USAGE_KWH) {
            return new Result(Error.OUT_OF_RANGE, 0);
        }
        return new Result(null, usage);
    }

    public static final class Result {
        private final Error error;
        private final int usage;

        private Result(Error error, int usage) {
            this.error = error;
            this.usage = usage;
        }

        public Error getError() {
            return error;
        }

        public boolean isValid() {
            return error == null;
        }

        public int getUsage() {
            if (error != null) {
                throw new IllegalStateException("Usage is not valid: " + error);
            }
            return usage;
        }
    }
}
