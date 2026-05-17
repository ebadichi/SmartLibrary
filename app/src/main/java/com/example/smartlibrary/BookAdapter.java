package com.example.smartlibrary;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    private ArrayList<Book> booksList;
    private OnBookDeleteListener deleteListener;

    public interface OnBookDeleteListener {
        void onDeleteClick(Book book);
    }

    public BookAdapter(ArrayList<Book> booksList, OnBookDeleteListener deleteListener) {
        this.booksList = booksList;
        this.deleteListener = deleteListener;
    }

    public void updateList(ArrayList<Book> newList) {
        this.booksList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.book_item, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book book = booksList.get(position);

        if (book != null) {
            holder.tvTitle.setText(book.getTitle() != null ? book.getTitle() : "ללא שם");
            holder.tvAuthor.setText("מחבר: " + (book.getAuthor() != null ? book.getAuthor() : "לא ידוע"));
            holder.tvCategory.setText(book.getCategory() != null ? book.getCategory() : "כללי");
            holder.tvId.setText(" | מזהה: " + (book.getId() != null ? book.getId() : "---"));

            // --- הטיפול החכם בתמונת ברירת מחדל ---

            // הגדרת אייקון ברירת המחדל שיופיע אם אין תמונה
            int defaultImage = R.drawable.book;// אפשר להחליף לאייקון של ספר יפה יותר

            Glide.with(holder.itemView.getContext())
                    .load(book.getImageUrl()) // מנסה לטעון את הלינק מה-Firebase

                    // 1. תמונה זמנית בזמן הטעינה
                    .placeholder(defaultImage)

                    // 2. תמונה שמופיעה אם הלינק שבור או ריק
                    .error(defaultImage)

                    // 3. חיתוך למרכז כדי שהתמונה לא תיראה מעוכה
                    .centerCrop()

                    .into(holder.ivBookImage); // מכניס את התמונה ל-ImageView

            holder.btnDelete.setOnClickListener(v -> {
                if (deleteListener != null) {
                    deleteListener.onDeleteClick(book);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return booksList != null ? booksList.size() : 0;
    }

    public static class BookViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvAuthor, tvCategory, tvId;
        ImageView ivBookImage;
        ImageButton btnDelete;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvBookTitle);
            tvAuthor = itemView.findViewById(R.id.tvBookAuthor);
            tvCategory = itemView.findViewById(R.id.tvBookCategory);
            tvId = itemView.findViewById(R.id.tvBookId);
            ivBookImage = itemView.findViewById(R.id.ivBookImage);
            btnDelete = itemView.findViewById(R.id.btnDeleteBook);
        }
    }
}