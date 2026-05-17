package com.example.smartlibrary;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin); // וודא שזה שם ה-XML המעודכן שלך

        // --- אזור קוראים ---
        // חיבור כפתור הוספת קורא
        findViewById(R.id.btnAddReader).setOnClickListener(v ->
                startActivity(new Intent(this, AddReaderActivity.class)));

        // חיבור כפתור ניהול קוראים (רשימה והסרה)
        findViewById(R.id.btnManageReaders).setOnClickListener(v ->
                startActivity(new Intent(this, RemoveReaderActivity.class)));


        // --- אזור ספרים ---
        // חיבור כפתור הוספת ספר
        findViewById(R.id.btnAddBook).setOnClickListener(v ->
                startActivity(new Intent(this, AddBookActivity.class)));

        // חיבור כפתור ניהול ספרים (רשימה והסרה)
        findViewById(R.id.btnManageBooks).setOnClickListener(v ->
                startActivity(new Intent(this, RemoveBookActivity.class)));


        // --- אזור הגדרות (קנס ותקופת השאלה) ---
        EditText etFine = findViewById(R.id.etDailyFine);
        EditText etPeriod = findViewById(R.id.etLoanDays);
        Button btnUpdateFine = findViewById(R.id.btnUpdateFine);
        Button btnUpdatePeriod = findViewById(R.id.btnUpdateLoanDays);
        Button btnBack = findViewById(R.id.btnAdminBack);

        // הצגת ערכים נוכחיים מהמנהל (כדי שהמשתמש יראה מה מוגדר כרגע)
        etFine.setText(String.valueOf(LibraryManager.getInstance().dailyFine));
        etPeriod.setText(String.valueOf(LibraryManager.getInstance().defaultLoanPeriod));

        // כפתור עדכון קנס
        btnUpdateFine.setOnClickListener(v -> {
            try {
                double fine = Double.parseDouble(etFine.getText().toString());
                int period = Integer.parseInt(etPeriod.getText().toString()); // לוקח גם את התקופה הנוכחית
                LibraryManager.getInstance().updateSettings(fine, period);
                Toast.makeText(this, "סכום הקנס עודכן!", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "נא להזין סכום תקין", Toast.LENGTH_SHORT).show();
            }
        });

        // כפתור עדכון ימי השאלה
        btnUpdatePeriod.setOnClickListener(v -> {
            try {
                double fine = Double.parseDouble(etFine.getText().toString()); // לוקח גם את הקנס הנוכחי
                int period = Integer.parseInt(etPeriod.getText().toString());
                LibraryManager.getInstance().updateSettings(fine, period);
                Toast.makeText(this, "תקופת ההשאלה עודכנה!", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "נא להזין מספר ימים תקין", Toast.LENGTH_SHORT).show();
            }
        });

        // כפתור חזרה
        btnBack.setOnClickListener(v -> finish());
    }
}