package com.example.final_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BorrowedAdapter extends RecyclerView.Adapter<BorrowedAdapter.BorrowedHolder> {

    private Context context;
    private List<BorrowData> borrowList;

    public BorrowedAdapter(Context context, List<BorrowData> borrowList) {
        this.context = context;
        this.borrowList = borrowList;
    }
    @NonNull
    @Override
    public BorrowedAdapter.BorrowedHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.borrow_item,parent,false);
        BorrowedHolder holder = new BorrowedHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull BorrowedAdapter.BorrowedHolder holder, int position) {

        BorrowData data = borrowList.get(position);
        holder.tvStudentName.setText("Student: " + data.getStudentName());
        holder.tvBookTitle.setText("Book: " + data.getBookTitle());
        holder.tvBorrowDate.setText("Date: " + data.getBorrowDate());
    }

    @Override
    public int getItemCount() {
        return borrowList.size();
    }

    public class BorrowedHolder extends RecyclerView.ViewHolder {

        TextView tvStudentName, tvBookTitle, tvBorrowDate;
        public BorrowedHolder(@NonNull View itemView) {
            super(itemView);
            tvStudentName = itemView.findViewById(R.id.txtStudentN);
            tvBookTitle = itemView.findViewById(R.id.txtbook);
            tvBorrowDate = itemView.findViewById(R.id.txtDate);
        }
    }
}
