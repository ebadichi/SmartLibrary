package com.example.smartlibrary;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // אתחול המנהל (LibraryManager) כבר בטעינה הראשונה
        LibraryManager.getInstance();

        // חיבור כפתור הניהול
        Button btnAdmin = findViewById(R.id.btnAdminMode);

        btnAdmin.setOnClickListener(v -> {
            // מעבר למסך הניהול
            Intent intent = new Intent(MainActivity.this, AdminActivity.class);
            startActivity(intent);
        });

        // הגדרת כפתור קטלוג (כרגע רק הודעה או הכנה לעתיד)
        findViewById(R.id.btnViewBooks).setOnClickListener(v -> {
            // כאן תוכל להוסיף מעבר למסך רשימת ספרים לקריאה בלבד
        });
    }
}