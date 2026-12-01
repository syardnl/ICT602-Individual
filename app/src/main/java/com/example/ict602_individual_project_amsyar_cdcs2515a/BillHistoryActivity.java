package com.example.ict602_individual_project_amsyar_cdcs2515a;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class BillHistoryActivity extends AppCompatActivity {
    private BillStore store;
    private BillAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bill_history);
        Screens.showUpButton(this);

        ListView list = findViewById(R.id.bill_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.bill_history), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            list.setPadding(0, 0, 0, systemBars.bottom);
            return insets;
        });

        store = new BillStore(this);
        adapter = new BillAdapter(this);
        list.setAdapter(adapter);
        list.setEmptyView(findViewById(R.id.bill_list_empty));
        list.setOnItemClickListener((parent, view, position, id) ->
                startActivity(BillDetailsActivity.intentFor(this, id)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Bill> bills = store.listAllByMonth();
        adapter.clear();
        adapter.addAll(bills);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    private static final class BillAdapter extends ArrayAdapter<Bill> {
        BillAdapter(Context context) {
            super(context, R.layout.item_bill);
        }

        @NonNull
        @Override
        public View getView(int position, View convertView, @NonNull ViewGroup parent) {
            View row = convertView != null ? convertView
                    : LayoutInflater.from(getContext()).inflate(R.layout.item_bill, parent, false);
            Bill bill = getItem(position);
            if (bill != null) {
                ((TextView) row.findViewById(R.id.bill_month))
                        .setText(Months.name(getContext(), bill.getMonth()));
                ((TextView) row.findViewById(R.id.bill_final_cost))
                        .setText(MoneyFormatter.format(bill.getFinalCost()));
            }
            return row;
        }

        @Override
        public long getItemId(int position) {
            Bill bill = getItem(position);
            return bill != null ? bill.getId() : Bill.UNSAVED_ID;
        }

        @Override
        public boolean hasStableIds() {
            return true;
        }
    }
}
