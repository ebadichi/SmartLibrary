package com.example.smartlibrary;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;

public class LibraryManager {
    private static LibraryManager instance;
    private DatabaseReference db = FirebaseDatabase.getInstance().getReference();

    public double dailyFine = 2.0;
    public int defaultLoanPeriod = 14;
    private int loanCounter = 0;

    public ArrayList<Book> allBooks = new ArrayList<>();
    public ArrayList<Reader> allReaders = new ArrayList<>();
    public ArrayList<Loan> allLoans = new ArrayList<>();

    public static synchronized LibraryManager getInstance() {
        if (instance == null) instance = new LibraryManager();
        return instance;
    }

    private LibraryManager() {
        loadDataFromFirebase();
    }

    private void loadDataFromFirebase() {
        // טעינת הגדרות (קנס, ימי השאלה ומונה השאלות)
        db.child("settings").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    if (snapshot.hasChild("dailyFine"))
                        dailyFine = snapshot.child("dailyFine").getValue(Double.class);
                    if (snapshot.hasChild("defaultLoanPeriod"))
                        defaultLoanPeriod = snapshot.child("defaultLoanPeriod").getValue(Integer.class);
                    if (snapshot.hasChild("loanCounter"))
                        loanCounter = snapshot.child("loanCounter").getValue(Integer.class);
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        // טעינת ספרים
        db.child("books").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                allBooks.clear();
                for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                    Book book = postSnapshot.getValue(Book.class);
                    if (book != null) allBooks.add(book);
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        // טעינת קוראים - מעודכן ל-"readers"
        db.child("readers").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                allReaders.clear();
                for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                    Reader reader = postSnapshot.getValue(Reader.class);
                    if (reader != null) allReaders.add(reader);
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        // טעינת השאלות
        db.child("loans").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                allLoans.clear();
                for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                    Loan loan = postSnapshot.getValue(Loan.class);
                    if (loan != null) allLoans.add(loan);
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    // הוספת ספר חדש
    public void addBook(String title, String author, String category, String imageUrl) {
        String bookId = db.child("books").push().getKey();
        if (bookId != null) {
            Book newBook = new Book(bookId, title, author, category, imageUrl);
            db.child("books").child(bookId).setValue(newBook);
            // אין צורך ב-allBooks.add כי ה-Listener למעלה מעדכן אוטומטית
        }
    }

    // מחיקת ספר
    public void removeBook(String bookId) {
        db.child("books").child(bookId).removeValue();
    }

    // הוספת קורא - מעודכן ל-"readers"
    public void addReader(String id, String name, String phone, String address, int birthYear) {
        Reader newReader = new Reader(id, name, phone, address, birthYear);
        db.child("readers").child(id).setValue(newReader);
        // ה-Listener יעדכן את הרשימה המקומית (allReaders) לבד
    }

    // מחיקת קורא - מעודכן ל-"readers"
    public void removeBorrower(String id) {
        db.child("readers").child(id).removeValue()
                .addOnSuccessListener(aVoid -> Log.d("Firebase", "Reader deleted successfully"))
                .addOnFailureListener(e -> Log.e("Firebase", "Error deleting reader", e));
    }

    // יצירת השאלה חדשה וסנכרון המונה
    public void createLoan(String bookId, String borrowerId, String date) {
        loanCounter++;
        Loan newLoan = new Loan(loanCounter, bookId, borrowerId, date);
        db.child("loans").child(String.valueOf(loanCounter)).setValue(newLoan);
        db.child("settings").child("loanCounter").setValue(loanCounter);
        // עדכון סטטוס הספר למושאל
        db.child("books").child(bookId).child("isLoaned").setValue(true);
    }

    // עדכון קנס וזמן השאלה
    public void updateSettings(double newFine, int newPeriod) {
        db.child("settings").child("dailyFine").setValue(newFine);
        db.child("settings").child("defaultLoanPeriod").setValue(newPeriod);
    }
}