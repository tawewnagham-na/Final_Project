package com.example.final_project;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class Managebook extends AppCompatActivity {

ImageView mv ;
    RecyclerView recyclerView;
    FloatingActionButton fbAdd;
   ArrayList<Book> books ;
    DatabaseHelper dbHelper;
    AdapterForManageBook adapter;

    ActivityResultLauncher<Intent> launcher;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_managebook);



        dbHelper = new DatabaseHelper(this);
        books = new ArrayList<>();
        mv=findViewById(R.id.back);
        recyclerView = findViewById(R.id.recyclerViewBooks);
        adapter = new AdapterForManageBook(this, books, dbHelper, launcher);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        fbAdd = findViewById(R.id.floatingActionButton);


mv.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent i =new Intent(Managebook.this, AdminHome_activity.class);
        startActivity(i);
        finish();
    }
});
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Book updatedBook = (Book) result.getData().getSerializableExtra("updatedBook");
                        int position = result.getData().getIntExtra("position", -1);
                        if (updatedBook != null && position != -1) {
                            adapter.updateBook(position, updatedBook);
                        }
                    }
                }
        );

        loadBooksFromDB();

        fbAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View view = LayoutInflater.from(Managebook.this).inflate(R.layout.dialog_add_book, null);
                EditText etTitle = view.findViewById(R.id.etTitle);
                EditText etDescription = view.findViewById(R.id.etDescription);
                EditText etCategory = view.findViewById(R.id.etCategory);
                EditText etAuthor = view.findViewById(R.id.etAuthor);

                AlertDialog.Builder builder = new AlertDialog.Builder(Managebook.this);
                builder.setTitle("Add Book");
                builder.setView(view);
                builder.setPositiveButton("Add", (dialog, which) -> {

                    String title = etTitle.getText().toString().trim();
                    String desc = etDescription.getText().toString().trim();
                    String category = etCategory.getText().toString().trim();
                    String author = etAuthor.getText().toString().trim();
                   addBook(title,author,category,desc);
                });
                builder.setNegativeButton("Cancel", null);
                builder.show();
            }
        });



    }
    private void addBook(String title, String author, String category, String description){

        if (title.isEmpty()||author.isEmpty()||category.isEmpty()||description.isEmpty()){
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;

        }
        // حفظ الكتاب في قاعدة البيانات
       long id = dbHelper.insertBook(title, author, category, description);//في خطا هنا

        if (id !=-1) {
            // إنشاء كائن Book بال ID الناتج من القاعدة
            Book book = new Book((int) id, title, category, author, description);
            books.add(book);
            adapter.notifyItemInserted(books.size() - 1);
            Toast.makeText(this, "Book added successfully", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Failed to add book", Toast.LENGTH_SHORT).show();
        }

    }

    private void loadBooksFromDB() {
        books.clear();
        books.addAll(dbHelper.getAllBooks());
        adapter = new AdapterForManageBook(this, books, dbHelper, launcher);
        recyclerView.setAdapter(adapter);
    }





    }


