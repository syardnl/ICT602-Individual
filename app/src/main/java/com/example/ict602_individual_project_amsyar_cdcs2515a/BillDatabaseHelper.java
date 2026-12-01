package com.example.ict602_individual_project_amsyar_cdcs2515a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

final class BillDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "bills.db";
    private static final int DATABASE_VERSION = 1;

    static final String TABLE_BILLS = "bills";
    static final String COLUMN_ID = "_id";
    static final String COLUMN_MONTH = "month";
    static final String COLUMN_USAGE = "usage_kwh";
    static final String COLUMN_REBATE = "rebate_percent";
    static final String COLUMN_TOTAL_CHARGES = "total_charges";
    static final String COLUMN_FINAL_COST = "final_cost";

    private static BillDatabaseHelper instance;

    static synchronized BillDatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new BillDatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private BillDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_BILLS + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_MONTH + " INTEGER NOT NULL UNIQUE CHECK (" + COLUMN_MONTH
                + " BETWEEN 1 AND 12), "
                + COLUMN_USAGE + " INTEGER NOT NULL, "
                + COLUMN_REBATE + " INTEGER NOT NULL, "
                + COLUMN_TOTAL_CHARGES + " TEXT NOT NULL, "
                + COLUMN_FINAL_COST + " TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }
}
