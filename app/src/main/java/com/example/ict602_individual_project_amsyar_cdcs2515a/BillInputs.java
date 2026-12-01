package com.example.ict602_individual_project_amsyar_cdcs2515a;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import com.google.android.material.slider.Slider;
import com.google.android.material.textfield.TextInputLayout;

public final class BillInputs {
    public static final class Values {
        public final int month;
        public final int usage;
        public final int rebate;

        Values(int month, int usage, int rebate) {
            this.month = month;
            this.usage = usage;
            this.rebate = rebate;
        }
    }

    private final Spinner monthSpinner;
    private final TextInputLayout usageLayout;
    private final EditText usageField;
    private final Slider rebateSlider;
    private final TextView rebateValue;

    private Runnable onChanged = () -> { };
    private int selectedMonthPosition;

    public BillInputs(View root) {
        monthSpinner = root.findViewById(R.id.month_spinner);
        usageLayout = root.findViewById(R.id.usage_layout);
        usageField = root.findViewById(R.id.usage_field);
        rebateSlider = root.findViewById(R.id.rebate_slider);
        rebateValue = root.findViewById(R.id.rebate_value);

        ArrayAdapter<CharSequence> months = ArrayAdapter.createFromResource(
                root.getContext(), R.array.month_names, android.R.layout.simple_spinner_item);
        months.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        monthSpinner.setAdapter(months);
        selectedMonthPosition = Months.toPosition(Months.current());
        monthSpinner.setSelection(selectedMonthPosition);
        monthSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position != selectedMonthPosition) {
                    selectedMonthPosition = position;
                    onChanged.run();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        usageField.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                usageLayout.setError(null);
                onChanged.run();
            }
        });

        rebateSlider.setValueFrom(BillCalculator.MIN_REBATE_PERCENT);
        rebateSlider.setValueTo(BillCalculator.MAX_REBATE_PERCENT);
        rebateSlider.setStepSize(1);
        rebateSlider.setValue(BillCalculator.MIN_REBATE_PERCENT);
        rebateSlider.setLabelFormatter(this::formatRebate);
        showRebate(BillCalculator.MIN_REBATE_PERCENT);
        rebateSlider.addOnChangeListener((slider, value, fromUser) -> {
            showRebate(Math.round(value));
            onChanged.run();
        });
    }

    public void setOnChangedListener(Runnable listener) {
        onChanged = listener;
    }

    public void setValues(Bill bill) {
        selectedMonthPosition = Months.toPosition(bill.getMonth());
        monthSpinner.setSelection(selectedMonthPosition);
        usageField.setText(String.valueOf(bill.getUsage()));
        rebateSlider.setValue(bill.getRebate());
    }

    public Values validate() {
        UsageValidator.Result usage = UsageValidator.validate(usageField.getText().toString());
        if (!usage.isValid()) {
            usageLayout.setError(errorMessage(usage.getError()));
            return null;
        }
        usageLayout.setError(null);
        return new Values(
                Months.fromPosition(monthSpinner.getSelectedItemPosition()),
                usage.getUsage(),
                Math.round(rebateSlider.getValue()));
    }

    private String errorMessage(UsageValidator.Error error) {
        switch (error) {
            case BLANK:
                return usageField.getContext().getString(R.string.usage_error_blank);
            case OUT_OF_RANGE:
            default:
                return usageField.getContext().getString(R.string.usage_error_out_of_range,
                        BillCalculator.MIN_USAGE_KWH, BillCalculator.MAX_USAGE_KWH);
        }
    }

    private void showRebate(int rebate) {
        rebateValue.setText(formatRebate(rebate));
    }

    private String formatRebate(float rebate) {
        return rebateValue.getContext().getString(R.string.rebate_percent, Math.round(rebate));
    }
}
