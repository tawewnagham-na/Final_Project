package com.example.final_project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class activity_search_book extends AppCompatActivity {

    ImageView mv ;
    EditText etSearch;
    Button btnSearch;
    RecyclerView recyclerView;
    DatabaseHelper dbHelper;
    List<Book> bookList = new ArrayList<>();
    BookAdapter2 adapter;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_book);

        mv=findViewById(R.id.back8);
        etSearch = findViewById(R.id.etSearch);
        btnSearch = findViewById(R.id.btnSearch);
        recyclerView = findViewById(R.id.recyclerViewSearchResults);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        dbHelper = new DatabaseHelper(this);
        adapter = new BookAdapter2(this, bookList);
        recyclerView.setAdapter(adapter);

        mv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(activity_search_book.this, StudentHome_activity.class);
                startActivity(i);
                finish();
            }
        });
        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String query = etSearch.getText().toString().trim();
                if (!query.isEmpty()) {
                    searchBooks(query);
                } else {
                    Toast.makeText(activity_search_book.this, "Write title for search", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

        private void searchBooks(String text) {
        bookList.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM books WHERE title LIKE ?", new String[]{"%" + text + "%"});//علامة في المئه لاحضار كل العنوانين التي تحتوي على كلمة التي يبحث عنها المستخدم

        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") String title = cursor.getString(cursor.getColumnIndex("title"));
                @SuppressLint("Range") String author = cursor.getString(cursor.getColumnIndex("author"));
                @SuppressLint("Range") String description = cursor.getString(cursor.getColumnIndex("description"));
                @SuppressLint("Range") String category = cursor.getString(cursor.getColumnIndex("category"));

                bookList.add(new Book(0, title, author, category,description ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        adapter.notifyDataSetChanged();
    }}