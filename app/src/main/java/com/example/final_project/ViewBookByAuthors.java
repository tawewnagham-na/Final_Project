package com.example.final_project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ViewBookByAuthors extends AppCompatActivity {
    Spinner spinnerAuthors;
    RecyclerView recyclerView;
    DatabaseHelper dbHelper;
    List<Book> bookList;
    ImageView mv ;
    BookAdapter2 bookAdapter;
    List<String> authorList;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_book_by_authors);

        mv=findViewById(R.id.back5);
        spinnerAuthors = findViewById(R.id.spinnerAuthors);
        recyclerView = findViewById(R.id.recyclerViewBooksByAuthor);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        mv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(ViewBookByAuthors.this, StudentHome_activity.class);
                startActivity(i);
                finish();
            }
        });
        dbHelper = new DatabaseHelper(this);

        if(dbHelper.getAllAuthors().size() == 0) {
            dbHelper.addAuthor("Robert C. Martin");
            dbHelper.addAuthor("Stephen Hawking");
            dbHelper.addAuthor("F. Scott Fitzgerald");
            dbHelper.addAuthor("Winston Churchill");
        }




        loadAuthors();//تحميل المؤلفين في السبينر
    }
    private void loadAuthors() {
        authorList = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT name FROM authors", null);
        if (cursor.moveToFirst()) {
            do {
                authorList.add(cursor.getString(0));//اضافتها على الليست
            } while (cursor.moveToNext());
        }
        cursor.close();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, authorList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAuthors.setAdapter(adapter);//اعداد الادابتر واعطاءه للسبينر

        spinnerAuthors.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedAuthor = authorList.get(position);
                loadBooksByAuthor(selectedAuthor);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    @SuppressLint("Range")
    private void loadBooksByAuthor(String authorName) {
        bookList = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();


        // أول شيء نجيب ID المؤلف
        Cursor authorCursor = db.rawQuery("SELECT id FROM authors WHERE name = ?", new String[]{authorName});
        int authorID = -1;

        if (authorCursor.moveToFirst()) {
            authorID = authorCursor.getInt(authorCursor.getColumnIndex("id"));
        }
        authorCursor.close();

        if (authorID == -1) {
            // ما لقي المؤلف
            return;
        }

        Cursor cursor = db.rawQuery("SELECT * FROM books WHERE authorID = ?", new String[]{String.valueOf(authorID)});
        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") int id = cursor.getInt(cursor.getColumnIndex("id"));
                @SuppressLint("Range") String title = cursor.getString(cursor.getColumnIndex("title"));
                @SuppressLint("Range") String description = cursor.getString(cursor.getColumnIndex("description"));
                @SuppressLint("Range") String category = cursor.getString(cursor.getColumnIndex("category"));

                bookList.add(new Book(id, title, authorName, description, category));
            } while (cursor.moveToNext());
        }
        cursor.close();

        bookAdapter = new BookAdapter2(this, bookList);
        recyclerView.setAdapter(bookAdapter);
    }

    }