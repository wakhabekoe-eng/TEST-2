package com.example.student_registration;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etStudentName, etAge, etClassLevel, etParentContact;
    private Button btnSubmit;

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

        etStudentName = findViewById(R.id.etStudentName);
        etAge = findViewById(R.id.etAge);
        etClassLevel = findViewById(R.id.etClassLevel);
        etParentContact = findViewById(R.id.etParentContact);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get the text from each input field
                String studentName = etStudentName.getText().toString().trim();
                String age = etAge.getText().toString().trim();
                String classLevel = etClassLevel.getText().toString().trim();
                String parentContact = etParentContact.getText().toString().trim();

                if (studentName.isEmpty() || age.isEmpty() || classLevel.isEmpty() || parentContact.isEmpty()) {
                    // Show error Toast if any field is empty
                    Toast.makeText(MainActivity.this,
                            getString(R.string.msg_fill_all_fields),
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this,
                            getString(R.string.msg_registration_success),
                            Toast.LENGTH_LONG).show();

                    etStudentName.setText("");
                    etAge.setText("");
                    etClassLevel.setText("");
                    etParentContact.setText("");
                }
            }
        });
    }
}