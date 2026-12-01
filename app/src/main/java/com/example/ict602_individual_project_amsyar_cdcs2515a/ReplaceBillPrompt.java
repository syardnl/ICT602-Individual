package com.example.ict602_individual_project_amsyar_cdcs2515a;

import android.content.Context;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public final class ReplaceBillPrompt {
    private ReplaceBillPrompt() {
    }

    public static void show(Context context, String monthName, Runnable onReplace) {
        new MaterialAlertDialogBuilder(context)
                .setMessage(context.getString(R.string.replace_bill_prompt, monthName))
                .setPositiveButton(R.string.replace, (dialog, which) -> onReplace.run())
                .setNegativeButton(R.string.cancel, null)
                .show();
    }
}
