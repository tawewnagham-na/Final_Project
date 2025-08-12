package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Register_activity extends AppCompatActivity {

    EditText etUsername, etPhone, etPassword, etConfirmPassword,etemail;
    RadioGroup roleGroup;
    RadioButton rbStudent, rbAdmin;
    Button btnRegister;
    ImageView ivBack;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etemail=findViewById(R.id.email);
        etUsername = findViewById(R.id.etUsername);
        etPhone = findViewById(R.id.etPhone);

        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        roleGroup = findViewById(R.id.roleGroup);
        rbStudent = findViewById(R.id.rbStudent);
        rbAdmin = findViewById(R.id.rbAdmin);
        btnRegister = findViewById(R.id.btnRegister);
        ivBack = findViewById(R.id.ivBack);
        db = new DatabaseHelper(Register_activity.this);

        int selectedRoleId = roleGroup.getCheckedRadioButtonId();
        if (selectedRoleId == -1) {
            Toast.makeText(Register_activity.this, "Please select a role", Toast.LENGTH_SHORT).show();
            return;
        }


        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Register_activity.this, Login_activity.class);
                startActivity(i);
                finish();
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString();
                String email=etemail.getText().toString();
                String phone = etPhone.getText().toString();
                String password = etPassword.getText().toString();
                String confirmPassword = etConfirmPassword.getText().toString().trim();
                String role = rbStudent.isChecked() ? "Student" : "Admin";


                // تحقق من الحقول
                if (username.isEmpty() || phone.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                    Toast.makeText(Register_activity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }
                // تحقق من تطابق كلمة المرور
                if (!password.equals(confirmPassword)) {
                    Toast.makeText(Register_activity.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (db.isUsernameTaken(username)) {
                    Toast.makeText(Register_activity.this, "Username already exists", Toast.LENGTH_SHORT).show();
                    return;
                }
                boolean isRegaister = db.registerUser(username,phone,password,role,email);
                if (isRegaister){
                    Toast.makeText(Register_activity.this, "Registration successful", Toast.LENGTH_SHORT).show();
                    if (role.equals("Admin")){
                        Intent i =new Intent(Register_activity.this, AdminHome_activity.class);
                        startActivity(i);

                    }else{
                        Intent intent=new Intent(Register_activity.this,StudentHome_activity.class);
                        startActivity(intent);

                    }
                    finish();


                }else {
                    Toast.makeText(Register_activity.this, "Registration failed", Toast.LENGTH_SHORT).show();
                }

            }


        });
    }
}
