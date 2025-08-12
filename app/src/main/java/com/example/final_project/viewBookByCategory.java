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

public class viewBookByCategory extends AppCompatActivity {
    Spinner spinnerCategory;
    RecyclerView recyclerView;
    DatabaseHelper dbHelper;
    List<Book> bookList;
    BookAdapter2 bookAdapter;
    ImageView mv ;

    String[] categories = {"Programming", "History", "Fiction", "Science"};

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_book_by_category);

        mv=findViewById(R.id.back4);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        recyclerView = findViewById(R.id.recyclerViewBooksByCategory);
        dbHelper = new DatabaseHelper(this);

        mv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(viewBookByCategory.this, StudentHome_activity.class);
                startActivity(i);
                finish();
            }
        });
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        spinnerCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                String selectedCategory = categories[i];
                loadBooksByCategory(selectedCategory);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }
//جلب الكتب من قاعدة البيانات حسب تصنيف معين وعرضها في الريسايكل
    @SuppressLint("Range")
    private void loadBooksByCategory(String category) {
        bookList = new ArrayList<>();//لتخزين الكتب التي ستعرض حسب التصنيف
        SQLiteDatabase db = dbHelper.getReadableDatabase();
//جلب جميع الصفوف من جدول الكتب حيث يكون عمود الكاتيجوري مساويا للتصنيف المطلوب
        Cursor cursor = db.rawQuery("SELECT * FROM books  WHERE LOWER(category) = LOWER(?)", new String[]{category}); // في خطا بالمسافه هنا يمكن
        if (cursor.moveToFirst()) {//اذا كانت تحتوي على كتب حسب التصنيف المراد يدخل اللوب
            do {
                @SuppressLint("Range")
                        //استخراج بيانات كل الكتب
                int id = cursor.getInt(cursor.getColumnIndex("id"));
                String title;
                title = cursor.getString(cursor.getColumnIndex("title"));
                String author = cursor.getString(cursor.getColumnIndex("author"));
                String description = cursor.getString(cursor.getColumnIndex("description"));
                String cat = cursor.getString(cursor.getColumnIndex("category"));

                bookList.add(new Book(id, title, author, description, cat));
            } while (cursor.moveToNext());
        }
        cursor.close();

        bookAdapter = new BookAdapter2(this, bookList);
        recyclerView.setAdapter(bookAdapter);
    }
}