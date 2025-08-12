package com.example.final_project;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdapterForManageBook  extends RecyclerView.Adapter<AdapterForManageBook.ManageViewHolder> {
    private Context context;
    private List<Book> bookList;

    private DatabaseHelper databseHelper;
    private ActivityResultLauncher<Intent> launcher;

    public AdapterForManageBook(Context context, List<Book> bookList, DatabaseHelper databseHelper,ActivityResultLauncher<Intent> launcher){
        this.context = context;
        this.bookList=bookList;
        this.launcher=launcher;
        this.databseHelper=databseHelper;
    }

    @NonNull
    @Override
    public AdapterForManageBook.ManageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.manage_item,parent,false);
        ManageViewHolder holder = new ManageViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterForManageBook.ManageViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Book book = bookList.get(position);
        holder.tvTitle.setText(book.getTitle());
        holder.tvAuthor.setText("By: " + book.getAuthor());
        holder.tvCategory.setText("Category: " + book.getCategory());
        holder.tvDescription.setText("Description: " + book.getDescription());


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, BookDetailsActivity.class);
                intent.putExtra("book", book);
                intent.putExtra("position", position);
                launcher.launch(intent);

            }
        });
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                AlertDialog.Builder alert = new AlertDialog.Builder(context);
                alert.setTitle("Delete Book");
                alert.setMessage("Are you sure you want to delete this book?");
                alert.setPositiveButton("Yes",(dialog, which) ->{
                    boolean deleted = databseHelper.deleteBook(book.getId());
                    if (deleted) {
                        bookList.remove(position);
                        notifyItemRemoved(position);
                        Toast.makeText(context, "Book deleted", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(context, "Delete failed", Toast.LENGTH_SHORT).show();
                    }
                });
                alert.setNegativeButton("No",null);
                alert.show();


                return true;
            }
        });
    }




    @Override
    public int getItemCount() {
        return bookList.size();
    }

    public void updateBook(int position, Book updatedBook) {
        boolean success  = databseHelper.updateBook(updatedBook.getId(),updatedBook.getTitle(),updatedBook.getAuthor(),updatedBook.getCategory(),updatedBook.getDescription());
        if (success ){
            bookList.set(position,updatedBook);
            notifyItemChanged(position);
            Toast.makeText(context, "Book updated successfully", Toast.LENGTH_SHORT).show();

        }else {

            Toast.makeText(context, "Failed to update book in DB", Toast.LENGTH_SHORT).show();
        }
    }

    public class ManageViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvAuthor, tvCategory,tvDescription;
        public ManageViewHolder(@NonNull View itemView) {

            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTilte);
            tvAuthor = itemView.findViewById(R.id.tvAuthor);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvDescription = itemView.findViewById(R.id.tvdescription);

        }
    }
}
