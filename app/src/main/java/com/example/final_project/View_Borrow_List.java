package com.example.final_project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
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

public class View_Borrow_List extends AppCompatActivity {
    RecyclerView rv;
    BorrowedAdapter adapter;
    ArrayList<BorrowData> borrowList;
    DatabaseHelper db;
    ImageView mv ;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_borrow_list);

        rv = findViewById(R.id.borrowedRecyclerView);
        db = new DatabaseHelper(this);
        borrowList = new ArrayList<>();
        mv=findViewById(R.id.back6);
        mv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(View_Borrow_List.this, AdminHome_activity.class);
                startActivity(i);
                finish();
            }
        });
        // استدعاء البيانات من قاعدة البيانات
        Cursor cursor = db.getAllBorrowedBooks();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String student = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_BORROW_STUDENT));
                String book = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_BORROW_BOOK_TITLE));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_BORROW_DATE));

                borrowList.add(new BorrowData(student, book, date));
            } while (cursor.moveToNext());

            cursor.close();
        }
        adapter = new BorrowedAdapter(this, borrowList);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

    }
}