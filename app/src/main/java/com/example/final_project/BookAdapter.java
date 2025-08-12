package com.example.final_project;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookHolder> {

    private Context context;
    private ArrayList<Book> bookList;




    public BookAdapter(Context context , ArrayList<Book> bookList ){
        this.context=context;
        this.bookList=bookList;

    }



    @NonNull
    @Override
    public BookHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.manage_item,parent,false);
        BookHolder holder = new BookHolder(v);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull BookAdapter.BookHolder holder, @SuppressLint("RecyclerView") int position) {
        Book book =bookList.get(position);
        holder.title.setText(book.getTitle());
        holder.category.setText(book.getCategory());
        holder.author.setText(book.getAuthor());
        holder.description.setText(book.getDescription());


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(context,borrow_book_details.class);
                i.putExtra("bookId", book.getId());

                context.startActivity(i);

            }
        });




    }

    @Override
    public int getItemCount() {
        return bookList.size();
    }


    public static class BookHolder extends RecyclerView.ViewHolder {

        TextView title,category,description,author;
        @SuppressLint("WrongViewCast")
        public BookHolder(@NonNull View itemView) {
            super(itemView);
            title=itemView.findViewById(R.id.tvTilte);
            category=itemView.findViewById(R.id.tvCategory);
            description=itemView.findViewById(R.id.tvdescription);
            author=itemView.findViewById(R.id.tvAuthor);



        }
    }


}
