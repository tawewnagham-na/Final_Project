package com.example.final_project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ManagAuthors_activity extends AppCompatActivity {

    ImageView mv;
    EditText etname;
    Button addAuthor;

    RecyclerView rv ;

    DatabaseHelper db;
    AuthorAdapter adapter;
    List<String>authorList;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manag_authors);
        db = new DatabaseHelper(this);
        etname=findViewById(R.id.etAuthor);
        addAuthor=findViewById(R.id.btnManageAuthor);
        rv = findViewById(R.id.recyclerViewAuthors);
        mv=findViewById(R.id.back2);
        authorList = db.getAllAuthors();
        adapter = new AuthorAdapter(ManagAuthors_activity.this,authorList);
        rv.setAdapter(adapter);
        rv.setLayoutManager(new LinearLayoutManager(this));

        mv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(ManagAuthors_activity.this, AdminHome_activity.class);
                startActivity(i);
                finish();
            }
        });
        addAuthor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etname.getText().toString();
                if (name.isEmpty()){
                    etname.setError("pleas enter the name of author");
                    return;
                }
                boolean insert = db.addAuthor(name);
                if (insert){
                    Toast.makeText(ManagAuthors_activity.this, "Add Author success", Toast.LENGTH_SHORT).show();
                    etname.setText("");//remove the value after add ;
                    // تحديث القائمة بعد الإضافة
                    authorList.clear(); // مسح القائمة أولاً
                    authorList.addAll(db.getAllAuthors()); // اضافة المؤلفين الجدد
                    adapter.notifyDataSetChanged(); // تحديّث العرض



                }else {
                    Toast.makeText(ManagAuthors_activity.this, "Invalid Add Author ", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}