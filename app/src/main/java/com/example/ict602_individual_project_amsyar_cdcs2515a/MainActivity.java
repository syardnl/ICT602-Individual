package com.example.ict602_individual_project_amsyar_cdcs2515a;

import android.content.Intent;
import android.database.SQLException;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private BillInputs inputs;
    private BillResults results;
    private BillStore store;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Screens.padForSystemBars(findViewById(R.id.main));

        results = new BillResults(findViewById(R.id.results_card));

        inputs = new BillInputs(findViewById(R.id.bill_inputs));
        inputs.setOnChangedListener(results::hide);

        store = new BillStore(this);

        findViewById(R.id.calculate_button).setOnClickListener(v -> calculate());
        findViewById(R.id.save_button).setOnClickListener(v -> save());
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_calculator, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_bill_history) {
            startActivity(new Intent(this, BillHistoryActivity.class));
            return true;
        }
        if (item.getItemId() == R.id.action_about) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private Bill calculate() {
        BillInputs.Values values = inputs.validate();
        if (values == null) {
            results.hide();
            return null;
        }
        Bill bill = Bill.calculate(values);
        results.show(bill);
        return bill;
    }

    private void save() {
        Bill bill = calculate();
        if (bill == null) {
            return;
        }
        String monthName = Months.name(this, bill.getMonth());
        if (store.findByMonth(bill.getMonth()) != null) {
            ReplaceBillPrompt.show(this, monthName, () -> replace(bill, monthName));
            return;
        }
        if (store.insert(bill) == -1) {
            showMessage(getString(R.string.bill_save_failed));
            return;
        }
        showMessage(getString(R.string.bill_saved, monthName));
    }

    private void replace(Bill bill, String monthName) {
        try {
            store.replaceByMonth(bill);
        } catch (SQLException e) {
            showMessage(getString(R.string.bill_save_failed));
            return;
        }
        showMessage(getString(R.string.bill_replaced, monthName));
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
