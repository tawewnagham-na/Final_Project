package com.example.final_project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BorrowedList_activity extends AppCompatActivity {
RecyclerView rv ;
BookAdapter adapter ;
ArrayList<Book> listBook;

DatabaseHelper db;
ImageView mv ;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_borrowed_list);

        mv=findViewById(R.id.back3);
        rv=findViewById(R.id.borrowedRecyclerView);
mv.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent i =new Intent(BorrowedList_activity.this, StudentHome_activity.class);
        startActivity(i);
        finish();
    }
});
        db=new DatabaseHelper(this);
        listBook=  db.getAvailableBooks();
        adapter=new BookAdapter(BorrowedList_activity.this,listBook);

        rv.setAdapter(adapter);
        rv.setLayoutManager(new LinearLayoutManager(this));







    }

    @Override
    protected void onResume() {
        super.onResume();
        listBook.clear();
        listBook.addAll(db.getAllBooks());
        adapter.notifyDataSetChanged();
    }
}