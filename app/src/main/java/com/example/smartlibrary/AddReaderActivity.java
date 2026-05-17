package com.example.smartlibrary;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Calendar;

public class AddReaderActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_reader);

        // 1. חיבור הרכיבים
        EditText etName = findViewById(R.id.etBorrowerName);
        EditText etId = findViewById(R.id.etBorrowerId);
        EditText etPhone = findViewById(R.id.etBorrowerPhone);
        EditText etAddress = findViewById(R.id.etBorrowerAddress);
        Spinner spBirthYear = findViewById(R.id.spBirthYear);

        Button btnSave = findViewById(R.id.btnSaveBorrower);
        Button btnBack = findViewById(R.id.btnBackToMain);

        // 2. מילוי הספינר בשנים (מ-1940 ועד היום)
        ArrayList<String> years = new ArrayList<>();
        years.add("בחר שנת לידה");
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        for (int i = currentYear; i >= 1940; i--) {
            years.add(String.valueOf(i));
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, years);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spBirthYear.setAdapter(adapter);

        // שמירת קורא עם בדיקות קלט
        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String idCard = etId.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String address = etAddress.getText().toString().trim();
            String birthYearStr = spBirthYear.getSelectedItem().toString();

            // --- בדיקות קלט (Validations) ---

            // א. בדיקת שם (לפחות 2 מילים)
            if (name.split("\\s+").length < 2) {
                etName.setError("נא להכניס שם ושם משפחה");
                etName.requestFocus();
                return;
            }

            // ב. בדיקת תעודת זהות (בדיוק 9 ספרות)
            if (idCard.length() != 9 || !idCard.matches("\\d+")) {
                etId.setError("נא להכניס תעודת זהות תקינה (9 ספרות)");
                etId.requestFocus();
                return;
            }

            // ג. בדיקת טלפון (9 או 10 ספרות)
            if (phone.length() < 9 || phone.length() > 10 || !phone.matches("\\d+")) {
                etPhone.setError("נא להכניס מספר טלפון תקין");
                etPhone.requestFocus();
                return;
            }

            // ד. בדיקת שנת לידה (חובה לבחור מהרשימה)
            if (birthYearStr.equals("בחר שנת לידה")) {
                Toast.makeText(this, "נא לבחור שנת לידה מהרשימה", Toast.LENGTH_SHORT).show();
                return;
            }

            // --- סוף בדיקות קלט ---

            // המרת השנה ל-int ושליחה ל-Manager
            int birthYearInt = Integer.parseInt(birthYearStr);
            LibraryManager.getInstance().addReader(idCard, name, phone, address, birthYearInt);

            Toast.makeText(this, "הקורא " + name + " נרשם בהצלחה", Toast.LENGTH_SHORT).show();

            // ניקוי שדות להוספה הבאה
            etName.setText("");
            etId.setText("");
            etPhone.setText("");
            etAddress.setText("");
            spBirthYear.setSelection(0);
            etName.requestFocus();
        });

        // חזרה
        btnBack.setOnClickListener(v -> finish());
    }
}