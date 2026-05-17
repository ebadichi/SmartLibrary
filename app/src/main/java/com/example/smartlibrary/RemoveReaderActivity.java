package com.example.smartlibrary;

import android.os.Bundle;
import android.widget.Button;
import android.widget.SearchView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class RemoveReaderActivity extends AppCompatActivity {

    private RecyclerView rvReaders;
    private ReaderAdapter adapter;
    private SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remove_reader);

        rvReaders = findViewById(R.id.rvReaders);
        searchView = findViewById(R.id.searchViewReaders);
        Button btnBack = findViewById(R.id.btnBackToMain);

        rvReaders.setLayoutManager(new LinearLayoutManager(this));

        // הגדרת האדפטר
        adapter = new ReaderAdapter(LibraryManager.getInstance().allReaders, reader -> {
            // שולח פקודת מחיקה לענן
            LibraryManager.getInstance().removeBorrower(reader.id);
            Toast.makeText(this, "הקורא " + reader.getName() + " הוסר", Toast.LENGTH_SHORT).show();
        });

        rvReaders.setAdapter(adapter);

        //  מאזין לשינויים ב-Firebase
        // בכל פעם שמישהו נמחק או מתווסף בענן, הרשימה על המסך תתעדכן מיד
        FirebaseDatabase.getInstance().getReference().child("readers")
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        // המנהל כבר מעדכן את allReaders בתוך loadDataFromFirebase,
                        // אנחנו רק צריכים להגיד לאדפטר שהרשימה במנהל השתנתה
                        adapter.updateList(LibraryManager.getInstance().allReaders);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {}
                });

        // לוגיקת החיפוש
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                ArrayList<Reader> filteredList = new ArrayList<>();
                for (Reader reader : LibraryManager.getInstance().allReaders) {
                    if (reader.getName().toLowerCase().contains(newText.toLowerCase()) ||
                            reader.getId().contains(newText)) {
                        filteredList.add(reader);
                    }
                }
                adapter.updateList(filteredList);
                return true;
            }
        });

        btnBack.setOnClickListener(v -> finish());
    }
}