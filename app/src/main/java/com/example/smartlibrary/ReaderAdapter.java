package com.example.smartlibrary;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Calendar;

// הקלאס הראשי
public class ReaderAdapter extends RecyclerView.Adapter<ReaderAdapter.ReaderViewHolder> {

    private ArrayList<Reader> readerList;
    private OnReaderDeleteListener deleteListener;

    // ממשק למחיקה
    public interface OnReaderDeleteListener {
        void onDeleteClick(Reader reader);
    }

    public ReaderAdapter(ArrayList<Reader> readerList, OnReaderDeleteListener deleteListener) {
        this.readerList = readerList;
        this.deleteListener = deleteListener;
    }

    // פונקציה לעדכון הרשימה בחיפוש
    public void updateList(ArrayList<Reader> newList) {
        this.readerList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ReaderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.reader_item, parent, false);
        return new ReaderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReaderViewHolder holder, int position) {
        Reader reader = readerList.get(position);

        holder.tvName.setText(reader.getName());
        holder.tvId.setText("ת.ז: " + reader.getId());
        holder.tvPhone.setText("טלפון: " + reader.getPhone());
        holder.tvAddress.setText("כתובת: " + reader.getAddress());

        // חישוב גיל
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        int age = currentYear - reader.getBirthYear();
        holder.tvAge.setText("גיל: " + age);

        holder.btnDelete.setOnClickListener(v -> {
            if (deleteListener != null) {
                deleteListener.onDeleteClick(reader);
            }
        });
    }

    @Override
    public int getItemCount() {
        return readerList.size();
    }

    public static class ReaderViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvId, tvPhone, tvAddress, tvAge;
        ImageButton btnDelete;

        public ReaderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvItemName);
            tvId = itemView.findViewById(R.id.tvItemId);
            tvPhone = itemView.findViewById(R.id.tvItemPhone);
            tvAddress = itemView.findViewById(R.id.tvItemAddress);
            tvAge = itemView.findViewById(R.id.tvItemAge);
            btnDelete = itemView.findViewById(R.id.btnDeleteBorrower);
        }
    }
}