package com.example.ict602_individual_project_amsyar_cdcs2515a;

import static com.example.ict602_individual_project_amsyar_cdcs2515a.BillDatabaseHelper.COLUMN_FINAL_COST;
import static com.example.ict602_individual_project_amsyar_cdcs2515a.BillDatabaseHelper.COLUMN_ID;
import static com.example.ict602_individual_project_amsyar_cdcs2515a.BillDatabaseHelper.COLUMN_MONTH;
import static com.example.ict602_individual_project_amsyar_cdcs2515a.BillDatabaseHelper.COLUMN_REBATE;
import static com.example.ict602_individual_project_amsyar_cdcs2515a.BillDatabaseHelper.COLUMN_TOTAL_CHARGES;
import static com.example.ict602_individual_project_amsyar_cdcs2515a.BillDatabaseHelper.COLUMN_USAGE;
import static com.example.ict602_individual_project_amsyar_cdcs2515a.BillDatabaseHelper.TABLE_BILLS;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public final class BillStore {
    private static final String[] ALL_COLUMNS = {
            COLUMN_ID, COLUMN_MONTH, COLUMN_USAGE, COLUMN_REBATE,
            COLUMN_TOTAL_CHARGES, COLUMN_FINAL_COST,
    };

    private final BillDatabaseHelper helper;

    public BillStore(Context context) {
        helper = BillDatabaseHelper.getInstance(context);
    }

    public Bill findByMonth(int month) {
        return findOne(COLUMN_MONTH + " = ?", String.valueOf(month));
    }

    public Bill findById(long id) {
        return findOne(COLUMN_ID + " = ?", String.valueOf(id));
    }

    public List<Bill> listAllByMonth() {
        List<Bill> bills = new ArrayList<>();
        try (Cursor cursor = helper.getReadableDatabase().query(TABLE_BILLS, ALL_COLUMNS,
                null, null, null, null, COLUMN_MONTH + " ASC")) {
            while (cursor.moveToNext()) {
                bills.add(read(cursor));
            }
        }
        return bills;
    }

    public long insert(Bill bill) {
        return helper.getWritableDatabase().insert(TABLE_BILLS, null, toValues(bill));
    }

    public long replaceByMonth(Bill bill) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.beginTransaction();
        try {
            db.delete(TABLE_BILLS, COLUMN_MONTH + " = ?",
                    new String[]{String.valueOf(bill.getMonth())});
            long id = db.insertOrThrow(TABLE_BILLS, null, toValues(bill));
            db.setTransactionSuccessful();
            return id;
        } finally {
            db.endTransaction();
        }
    }

    public boolean update(long id, Bill bill) {
        return updateById(helper.getWritableDatabase(), id, bill);
    }

    public boolean updateReplacingMonth(long id, Bill bill) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.beginTransaction();
        try {
            db.delete(TABLE_BILLS, COLUMN_MONTH + " = ? AND " + COLUMN_ID + " != ?",
                    new String[]{String.valueOf(bill.getMonth()), String.valueOf(id)});
            boolean updated = updateById(db, id, bill);
            if (updated) {
                db.setTransactionSuccessful();
            }
            return updated;
        } finally {
            db.endTransaction();
        }
    }

    public boolean delete(long id) {
        return helper.getWritableDatabase().delete(TABLE_BILLS,
                COLUMN_ID + " = ?", new String[]{String.valueOf(id)}) > 0;
    }

    private Bill findOne(String selection, String arg) {
        try (Cursor cursor = helper.getReadableDatabase().query(TABLE_BILLS, ALL_COLUMNS,
                selection, new String[]{arg}, null, null, null)) {
            return cursor.moveToFirst() ? read(cursor) : null;
        }
    }

    private static boolean updateById(SQLiteDatabase db, long id, Bill bill) {
        return db.update(TABLE_BILLS, toValues(bill),
                COLUMN_ID + " = ?", new String[]{String.valueOf(id)}) > 0;
    }

    private static ContentValues toValues(Bill bill) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_MONTH, bill.getMonth());
        values.put(COLUMN_USAGE, bill.getUsage());
        values.put(COLUMN_REBATE, bill.getRebate());
        values.put(COLUMN_TOTAL_CHARGES, StoredMoney.toColumn(bill.getTotalCharges()));
        values.put(COLUMN_FINAL_COST, StoredMoney.toColumn(bill.getFinalCost()));
        return values;
    }

    private static Bill read(Cursor cursor) {
        return new Bill(
                cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_MONTH)),
                cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USAGE)),
                cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_REBATE)),
                StoredMoney.fromColumn(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_CHARGES))),
                StoredMoney.fromColumn(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FINAL_COST))));
    }
}
