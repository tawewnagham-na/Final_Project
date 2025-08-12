package com.example.final_project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class StudentHome_activity extends AppCompatActivity {
Button profile , viewBookByCategory,borrowBook,searchBooks,viewBookByAuthor,logout;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_home);

        logout=findViewById(R.id.logout1);
       profile=findViewById(R.id.btnProfile);
       viewBookByCategory=findViewById(R.id.btnViewBookByCategory);
       borrowBook=findViewById(R.id.btnBorrowBook);
       searchBooks=findViewById(R.id.btnSearchBook);
       viewBookByAuthor=findViewById(R.id.btnViewBookByAuthor);

       viewBookByAuthor.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Intent i =new Intent(StudentHome_activity.this,ViewBookByAuthors.class);
               startActivity(i);
               finish();
           }
       });

       profile.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Intent i =new Intent(StudentHome_activity.this,Student_profile.class);
               startActivity(i);
               finish();
           }
       });
       viewBookByCategory.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Intent i =new Intent(StudentHome_activity.this, viewBookByCategory.class);
               startActivity(i);
               finish();
           }
       });
       borrowBook.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Intent i =new Intent(StudentHome_activity.this, BorrowedList_activity.class);
               startActivity(i);
               finish();
           }
       });
       searchBooks.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Intent i =new Intent(StudentHome_activity.this,activity_search_book.class);
               startActivity(i);
               finish();
           }
       });
       logout.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Intent i =new Intent(StudentHome_activity.this,Login_activity.class);
               startActivity(i);
               finish();
           }
       });




    }
}