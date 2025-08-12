package com.example.final_project;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class borrow_book_details extends AppCompatActivity {
    TextView titleText, authorText, categoryText, descriptionText;
    Button borrowBtn;

    DatabaseHelper helper;
    int bookId;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_borrow_book_details);

        titleText = findViewById(R.id.titleText);
        authorText = findViewById(R.id.authorText);
        categoryText = findViewById(R.id.categoryText);
        descriptionText = findViewById(R.id.descriptionText);
        borrowBtn = findViewById(R.id.borrowBtn);

        helper = new DatabaseHelper(this);
        bookId = getIntent().getIntExtra("bookId", -1);
        if (bookId != -1) {
            Book book = helper.getBookById(bookId);
            if (book != null) {
                titleText.setText(book.getTitle());
                authorText.setText("Author: " + book.getAuthor());
                categoryText.setText("Category: " + book.getCategory());
                descriptionText.setText(book.getDescription());
            }
        }
        borrowBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences pref = getSharedPreferences("UserPref", MODE_PRIVATE);
                String studentName = pref.getString("username", "Unknown Student");
                String borrowDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
                //اضافة سجل استعارة جديد في الداتا
                boolean success = helper.borrowBook(bookId, studentName, titleText.getText().toString(), borrowDate);
                if (success) {
                    Toast.makeText(getApplicationContext(), "Book borrowed successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(getApplicationContext(), "Failed to borrow book.", Toast.LENGTH_SHORT).show();
                }

            }

        });
    }
}