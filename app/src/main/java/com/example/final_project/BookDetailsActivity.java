package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class BookDetailsActivity extends AppCompatActivity {
    EditText etTitle;
    EditText etAuthor;
    EditText etCategory;
    EditText etDescription;
    Button btnUpdate;
    int  position;
    Book book;

    DatabaseHelper helper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_details);

        etTitle = findViewById(R.id.etTitleD);
        etAuthor = findViewById(R.id.etAuthorD);
        etCategory = findViewById(R.id.etCategoryD);
        etDescription = findViewById(R.id.etDescriptionD);

        btnUpdate = findViewById(R.id.btnUpdateD);


        helper = new DatabaseHelper(this);

//
// استلام
        Intent intent = getIntent();
        book = (Book) intent.getSerializableExtra("book");
        position = intent.getIntExtra("position", -1);

        if (book == null || position == -1) {
            Toast.makeText(this, "Error loading book data", Toast.LENGTH_SHORT).show();
            finish();
        }

//عرض


        if (book != null) {
            etTitle.setText(book.getTitle());
            etAuthor.setText(book.getAuthor());
            etCategory.setText(book.getCategory());
            etDescription.setText(book.getDescription());
        }
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                updateBook();
            }
        });


    }

    private void updateBook() {
        String title = etTitle.getText().toString().trim();
        String author = etAuthor.getText().toString().trim();
        String category = etCategory.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        if (title.isEmpty() || author.isEmpty() || category.isEmpty()) {
            Toast.makeText(BookDetailsActivity.this, "Please fill in all required fields", Toast.LENGTH_SHORT).show();
            return;
        }
        // تحديث الكتاب في قاعدة البيانات
        boolean updated = helper.updateBook(book.getId(), title, author, category, description);

        if (updated) {
            Toast.makeText(this, "Book updated successfully", Toast.LENGTH_SHORT).show();

            // تحديث بيانات الكتاب في الـ object قبل الإرجاع
            book.setTitle(title);
            book.setAuthor(author);
            book.setCategory(category);
            book.setDescription(description);

            Intent resultIntent = new Intent();
            resultIntent.putExtra("updatedBook", book);
            resultIntent.putExtra("position", position);
            setResult(RESULT_OK, resultIntent);

            finish(); // ارجع لشاشة إدارة الكتب
        } else {
            Toast.makeText(this, "Update failed", Toast.LENGTH_SHORT).show();
        }
    }


}