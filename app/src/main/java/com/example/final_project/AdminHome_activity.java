package com.example.final_project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AdminHome_activity extends AppCompatActivity {
Button  btnManageAuthors,btnManageBooks,btnBorrowedList,logout;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home);


        btnManageAuthors = findViewById(R.id.btnManageAuthors);
        btnManageBooks=findViewById(R.id.btnManageBook);
        btnBorrowedList = findViewById(R.id.btnBorrowedList);
        logout=findViewById(R.id.Logout);


        btnManageAuthors.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(AdminHome_activity.this, ManagAuthors_activity.class);
                startActivity(i);
                finish();
            }
        });
        btnManageBooks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(AdminHome_activity.this, Managebook.class);
                startActivity(i);
                finish();
            }
        });
        btnBorrowedList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(AdminHome_activity.this, View_Borrow_List.class);
                startActivity(i);
                finish();
            }
        });

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(AdminHome_activity.this, Login_activity.class);
                startActivity(i);
                finish();
            }
        });



    }
}