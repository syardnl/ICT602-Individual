package com.example.ict602_individual_project_amsyar_cdcs2515a;

import android.content.Context;

import java.util.Calendar;

public final class Months {
    private Months() {
    }

    public static int monthOf(Calendar date) {
        return date.get(Calendar.MONTH) + 1;
    }

    public static int current() {
        return monthOf(Calendar.getInstance());
    }

    public static int toPosition(int month) {
        return month - 1;
    }

    public static int fromPosition(int position) {
        return position + 1;
    }

    public static String name(Context context, int month) {
        return context.getResources().getStringArray(R.array.month_names)[toPosition(month)];
    }
}
