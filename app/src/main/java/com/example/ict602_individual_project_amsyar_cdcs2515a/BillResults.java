package com.example.ict602_individual_project_amsyar_cdcs2515a;

import android.view.View;
import android.widget.TextView;

public final class BillResults {
    private final View card;
    private final TextView totalChargesValue;
    private final TextView finalCostValue;

    public BillResults(View root) {
        card = root.findViewById(R.id.results_card);
        totalChargesValue = root.findViewById(R.id.total_charges_value);
        finalCostValue = root.findViewById(R.id.final_cost_value);
    }

    public void show(Bill bill) {
        totalChargesValue.setText(MoneyFormatter.format(bill.getTotalCharges()));
        finalCostValue.setText(MoneyFormatter.format(bill.getFinalCost()));
        card.setVisibility(View.VISIBLE);
    }

    public void hide() {
        card.setVisibility(View.GONE);
        totalChargesValue.setText(null);
        finalCostValue.setText(null);
    }
}
