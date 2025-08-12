package com.example.final_project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Login_activity extends AppCompatActivity {

    EditText user, password ;
    Button login;
    TextView signup;
    DatabaseHelper db ;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        user=findViewById(R.id.username);
        password=findViewById(R.id.password);
        login=findViewById(R.id.button_login);
        signup=findViewById(R.id.siginUp);
        db=new DatabaseHelper(Login_activity.this);

        login.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("Range")
            @Override
            public void onClick(View v) {
                String username = user.getText().toString();
                String pass = password.getText().toString();
                if (username.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(Login_activity.this, "All fields are required ", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (username.equalsIgnoreCase("Admin") && pass.equalsIgnoreCase("Admin")) {
                    Intent i = new Intent(Login_activity.this, AdminHome_activity.class);
                    startActivity(i);
                    finish();
                    return;
                }
                Cursor cursor = db.login(username, pass);


                @SuppressLint("Range") String role = null;
                if (cursor != null && cursor.moveToFirst()) {
                    role = cursor.getString(cursor.getColumnIndex("role"));
                    //تخزين بيانات بسيطه على ملف بهذا الايسم ويكون خاص ما حدا يقدر يوصلوا بحيث لما نسكر التطبيق ونرجع نقدر نسترجعها
                    SharedPreferences pref = getSharedPreferences("UserPref", MODE_PRIVATE);
                    SharedPreferences.Editor editor = pref.edit();
                    editor.putBoolean("isLoggedIn", true);//حفظ الحاله على انها تم تسجيل دخول
                    editor.putString("username", username);
                    // حفظ اسم المستخدم
                    editor.putString("role", role);
                    editor.apply();//تطبيق التغيرات
                    Toast.makeText(Login_activity.this, "Login success", Toast.LENGTH_SHORT).show();

                    if (role.equalsIgnoreCase("Admin")) {
                        startActivity(new Intent(Login_activity.this, AdminHome_activity.class));
                    } else {
                        startActivity(new Intent(Login_activity.this, StudentHome_activity.class));
                    }
                    finish();
                }else { //في خطا هنا
                    Toast.makeText(Login_activity.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                }


            }




        });
        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(Login_activity.this,Register_activity.class);
                startActivity(i);
            }
        });
    }

}