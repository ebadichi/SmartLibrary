package com.example.smartlibrary;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Arrays;
import java.util.List;

public class AddBookActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);

        EditText etTitle = findViewById(R.id.etBookTitle);
        EditText etAuthor = findViewById(R.id.etBookAuthor);
        EditText etImageUrl = findViewById(R.id.etBookImageUrl);
        Spinner spCategory = findViewById(R.id.etBookCategory);
        Button btnSave = findViewById(R.id.btnSaveBook);
        Button btnBack = findViewById(R.id.btnBackToMainFromBook);

        // רשימת הקטגוריות
        List<String> categories = Arrays.asList(
                "בחר קטגוריה", "ילדים", "קומיקס", "מתח", "אימה",
                "רומנטיקה", "היסטוריה", "טבע", "דת"
        );

        // הגדרת המתאם לספינר
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategory.setAdapter(adapter);

        // כפתור שמירה
        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String author = etAuthor.getText().toString().trim();
            String imageUrl = etImageUrl.getText().toString().trim();
            String category = spCategory.getSelectedItem().toString();

            // מניעת קריסה: בדיקה שנבחרו נתונים
            if (title.isEmpty() || author.isEmpty()) {
                Toast.makeText(this, "חובה למלא שם ומחבר", Toast.LENGTH_SHORT).show();
                return;
            }

            if (category.equals("בחר קטגוריה")) {
                Toast.makeText(this, "נא לבחור קטגוריה מהרשימה", Toast.LENGTH_SHORT).show();
                return;
            }

            if (imageUrl.isEmpty()) {
                imageUrl = "no_image";
            }

            LibraryManager.getInstance().addBook(title, author, category, imageUrl);

            Toast.makeText(this, "הספר '" + title + "' נוסף בהצלחה!", Toast.LENGTH_SHORT).show();

            etTitle.setText("");
            etAuthor.setText("");
            etImageUrl.setText("");
            spCategory.setSelection(0);
            etTitle.requestFocus();
        });

        btnBack.setOnClickListener(v -> finish());
    }
}