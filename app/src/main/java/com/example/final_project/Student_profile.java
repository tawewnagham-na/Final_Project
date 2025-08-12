package com.example.final_project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Student_profile extends AppCompatActivity {
    TextView studentName, studentEmail, studentPhone;
    RecyclerView rvBorrowHistory;
    BorrowedAdapter borrowedAdapter;
    ArrayList<BorrowData> borrowHistoryList;
    DatabaseHelper dbHelper;
    ImageView mv ;
    String currentStudentName;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_profile);

        studentName = findViewById(R.id.studentName);
        studentEmail = findViewById(R.id.studentEmail);
        studentPhone = findViewById(R.id.studentphone);
        rvBorrowHistory = findViewById(R.id.rvBorrowHistory);
        dbHelper = new DatabaseHelper(this);

        SharedPreferences pref = getSharedPreferences("UserPref", MODE_PRIVATE);
        currentStudentName = pref.getString("username", "Unknown Student");
        mv=findViewById(R.id.back7);
        mv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(Student_profile.this, StudentHome_activity.class);
                startActivity(i);
                finish();
            }
        });


        // تعبئة بيانات الطالب من قاعدة البيانات
        loadStudentData(currentStudentName);

       //اعداد الريسايكل لعرض السجلات
        borrowHistoryList = new ArrayList<>();
        borrowedAdapter = new BorrowedAdapter(this, borrowHistoryList);
        rvBorrowHistory.setLayoutManager(new LinearLayoutManager(this));
        rvBorrowHistory.setAdapter(borrowedAdapter);

        loadBorrowHistory(currentStudentName);


    }

    private void loadBorrowHistory(String currentStudentName) {
        borrowHistoryList.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_BORROW + " WHERE " + DatabaseHelper.COL_BORROW_STUDENT + " = ?", new String[]{String.valueOf(currentStudentName)});
        if (cursor.moveToFirst()) {
            do {
                String bookTitle = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_BORROW_BOOK_TITLE));
                String borrowDate = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_BORROW_DATE));
                borrowHistoryList.add(new BorrowData(currentStudentName, bookTitle, borrowDate)); //
            } while (cursor.moveToNext());
        }
        cursor.close();
        borrowedAdapter.notifyDataSetChanged();
    }

    private void loadStudentData(String currentStudentName) {
        Cursor cursor = dbHelper.getUserDetails(String.valueOf(currentStudentName));
        if (cursor != null && cursor.moveToFirst()) {
            String name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_USERNAME));
            String phone = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_PHONE));
            String email = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EMAIL));
            studentEmail.setText("Student Email : " + email);
            this.studentName.setText("Student Name : " + name);
            this.studentPhone.setText("Student Phone : " + phone);
            this.studentEmail.setText("Student Email : " + email);

            cursor.close();
        }
    }
}