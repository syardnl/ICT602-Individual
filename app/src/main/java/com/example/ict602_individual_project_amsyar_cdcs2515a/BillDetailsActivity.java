package com.example.ict602_individual_project_amsyar_cdcs2515a;

import android.content.Context;
import android.content.Intent;
import android.database.SQLException;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.function.BooleanSupplier;

public class BillDetailsActivity extends AppCompatActivity {
    private static final String EXTRA_BILL_ID = "bill_id";

    private long billId;
    private int savedMonth;
    private BillInputs inputs;
    private BillResults results;
    private BillStore store;

    public static Intent intentFor(Context context, long billId) {
        return new Intent(context, BillDetailsActivity.class).putExtra(EXTRA_BILL_ID, billId);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bill_details);
        Screens.showUpButton(this);
        Screens.padForSystemBars(findViewById(R.id.bill_details));

        store = new BillStore(this);
        billId = getIntent().getLongExtra(EXTRA_BILL_ID, Bill.UNSAVED_ID);
        Bill bill = store.findById(billId);
        if (bill == null) {
            finishWithMessage(getString(R.string.bill_not_found));
            return;
        }
        savedMonth = bill.getMonth();

        results = new BillResults(findViewById(R.id.results_card));

        inputs = new BillInputs(findViewById(R.id.bill_inputs));
        inputs.setValues(bill);
        inputs.setOnChangedListener(this::recalculate);
        recalculate();

        findViewById(R.id.update_button).setOnClickListener(v -> update());
        findViewById(R.id.delete_button).setOnClickListener(v -> confirmDelete());
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    private Bill recalculate() {
        BillInputs.Values values = inputs.validate();
        if (values == null) {
            results.hide();
            return null;
        }
        Bill bill = Bill.calculate(values);
        results.show(bill);
        return bill;
    }

    private void update() {
        Bill bill = recalculate();
        if (bill == null) {
            return;
        }
        String monthName = Months.name(this, bill.getMonth());
        if (Bill.updateReplacesAnotherBill(billId, store.findByMonth(bill.getMonth()))) {
            ReplaceBillPrompt.show(this, monthName,
                    () -> saveEditReplacingOtherBill(bill, monthName));
            return;
        }
        saveEdit(bill, monthName);
    }

    private void saveEdit(Bill bill, String monthName) {
        finishAfterWrite(() -> store.update(billId, bill), monthName);
    }

    private void saveEditReplacingOtherBill(Bill bill, String monthName) {
        finishAfterWrite(() -> store.updateReplacingMonth(billId, bill), monthName);
    }

    private void finishAfterWrite(BooleanSupplier write, String monthName) {
        boolean updated;
        try {
            updated = write.getAsBoolean();
        } catch (SQLException e) {
            updated = false;
        }
        if (!updated) {
            showMessage(getString(R.string.bill_save_failed));
            return;
        }
        finishWithMessage(getString(R.string.bill_updated, monthName));
    }

    private void confirmDelete() {
        String monthName = Months.name(this, savedMonth);
        new MaterialAlertDialogBuilder(this)
                .setMessage(getString(R.string.delete_bill_prompt, monthName))
                .setPositiveButton(R.string.delete, (dialog, which) -> delete(monthName))
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void delete(String monthName) {
        boolean deleted;
        try {
            deleted = store.delete(billId);
        } catch (SQLException e) {
            deleted = false;
        }
        if (!deleted) {
            showMessage(getString(R.string.bill_delete_failed));
            return;
        }
        finishWithMessage(getString(R.string.bill_deleted, monthName));
    }

    private void finishWithMessage(String message) {
        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
        finish();
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
