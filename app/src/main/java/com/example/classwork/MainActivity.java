package com.example.classwork;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editName;
    Spinner spinner;
    Button buttonSubmit,buttonCancel;
    TextView resultText;
    RadioGroup radioGenderGroup;
    RadioButton radioSelectedGender;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editName= findViewById(R.id.editName);
        spinner= findViewById(R.id.spinnerOptions);
        buttonSubmit= findViewById(R.id.buttonSubmit);
        buttonCancel= findViewById(R.id.buttonCancel);
        resultText = findViewById(R.id.resultText);
        radioGenderGroup= findViewById(R.id.radioGenderGroup);

        String[] options = {"Student", "Teacher", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, options);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        buttonSubmit.setOnClickListener(v -> {
                    String name = editName.getText().toString().trim();
                    if (name.isEmpty()) {
                        editName.setError("Please enter your name");
                        return;
                    }
                    int selectId = radioGenderGroup.getCheckedRadioButtonId();
                    String gender;
                    if (selectId != -1) {
                        radioSelectedGender = findViewById(selectId);
                        gender = radioSelectedGender.getText().toString();
                    } else {
                        Toast.makeText(MainActivity.this, "Please select a gender", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    String selectedOption = spinner.getSelectedItem().toString();
                    String result = "Name: " + name + "\nGender: " + gender + "\nSelected Option: " + selectedOption;
                    resultText.setText(result);
                });
                buttonCancel.setOnClickListener(v -> {
                    editName.setText("");
                    radioGenderGroup.clearCheck();
                    spinner.setSelection(0);
                    resultText.setText("Your result will be found here");
                });
    }
}