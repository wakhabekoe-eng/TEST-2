package com.example.symptom_checker;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etPatientName, etPatientAge;
    private CheckBox cbFever, cbCough, cbHeadache, cbStomachPain;
    private RadioGroup rgSeverity;
    private Button btnSubmit;
    private TextView tvSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        etPatientName = findViewById(R.id.etPatientName);
        etPatientAge = findViewById(R.id.etPatientAge);
        cbFever = findViewById(R.id.cbFever);
        cbCough = findViewById(R.id.cbCough);
        cbHeadache = findViewById(R.id.cbHeadache);
        cbStomachPain = findViewById(R.id.cbStomachPain);
        rgSeverity = findViewById(R.id.rgSeverity);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvSummary = findViewById(R.id.tvSummary);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitForm();
            }
        });
    }

    private void submitForm() {
        String name = etPatientName.getText().toString().trim();
        String age = etPatientAge.getText().toString().trim();

        if (name.isEmpty() || age.isEmpty()) {
            Toast.makeText(this, "Please enter name and age", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder symptomsBuilder = new StringBuilder();
        if (cbFever.isChecked()) symptomsBuilder.append("Fever, ");
        if (cbCough.isChecked()) symptomsBuilder.append("Cough, ");
        if (cbHeadache.isChecked()) symptomsBuilder.append("Headache, ");
        if (cbStomachPain.isChecked()) symptomsBuilder.append("Stomach Pain, ");

        String symptoms = symptomsBuilder.toString();
        if (symptoms.isEmpty()) {
            symptoms = "None";
        } else {
            // Remove trailing comma and space
            symptoms = symptoms.substring(0, symptoms.length() - 2);
        }

        int selectedSeverityId = rgSeverity.getCheckedRadioButtonId();
        String severity = "Not selected";
        if (selectedSeverityId != -1) {
            RadioButton selectedRadioButton = findViewById(selectedSeverityId);
            severity = selectedRadioButton.getText().toString();
        }

        String summary = "Patient Summary:\n\n" +
                "Name: " + name + "\n" +
                "Age: " + age + "\n" +
                "Symptoms: " + symptoms + "\n" +
                "Severity: " + severity;

        tvSummary.setText(summary);
        tvSummary.setVisibility(View.VISIBLE);
    }
}