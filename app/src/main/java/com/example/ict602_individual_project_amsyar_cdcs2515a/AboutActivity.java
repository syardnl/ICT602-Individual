package com.example.ict602_individual_project_amsyar_cdcs2515a;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_about);
        Screens.showUpButton(this);
        Screens.padForSystemBars(findViewById(R.id.about));

        ((TextView) findViewById(R.id.about_student_id)).setText(
                getString(R.string.about_student_id_line, getString(R.string.about_student_id)));
        ((TextView) findViewById(R.id.about_copyright)).setText(
                getString(R.string.about_copyright, getString(R.string.about_copyright_holder)));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
