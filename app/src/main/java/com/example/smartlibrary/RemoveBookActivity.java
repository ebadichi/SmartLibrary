package com.example.smartlibrary;

import android.os.Bundle;
import android.widget.Button;
import android.widget.SearchView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class RemoveBookActivity extends AppCompatActivity {

    private RecyclerView rvBooks;
    private BookAdapter adapter;
    private SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remove_book);

        rvBooks = findViewById(R.id.rvBooks);
        searchView = findViewById(R.id.searchViewBooks);
        Button btnBack = findViewById(R.id.btnBackToAdmin);

        rvBooks.setLayoutManager(new LinearLayoutManager(this));

        // הגדרת האדפטר עם פונקציית מחיקה בטוחה
        adapter = new BookAdapter(LibraryManager.getInstance().allBooks, book -> {
            int position = LibraryManager.getInstance().allBooks.indexOf(book);
            if (position != -1) {
                LibraryManager.getInstance().removeBook(book.getId());
                adapter.notifyItemRemoved(position);
                Toast.makeText(this, "הספר " + book.getTitle() + " נמחק", Toast.LENGTH_SHORT).show();
            }
        });

        rvBooks.setAdapter(adapter);

        // פונקציונליות החיפוש
        if (searchView != null) {
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override
                public boolean onQueryTextSubmit(String query) {
                    return false;
                }

                @Override
                public boolean onQueryTextChange(String newText) {
                    filterBooks(newText);
                    return true;
                }
            });
        }

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
    }

    // פונקציה לסינון הרשימה בזמן אמת
    private void filterBooks(String text) {
        ArrayList<Book> filteredList = new ArrayList<>();
        for (Book book : LibraryManager.getInstance().allBooks) {
            if (book.getTitle().toLowerCase().contains(text.toLowerCase()) ||
                    book.getAuthor().toLowerCase().contains(text.toLowerCase()) ||
                    book.getId().contains(text)) {
                filteredList.add(book);
            }
        }
        adapter.updateList(filteredList);
    }
}