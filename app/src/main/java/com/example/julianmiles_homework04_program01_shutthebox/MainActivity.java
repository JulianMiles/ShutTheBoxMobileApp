/// ======================
/// Author: Julian Miles
/// Date: 12/13/2026
/// Class: main, this page is the login page
/// Program: shut the box game with db for profile sign in + sign ups
package com.example.julianmiles_homework04_program01_shutthebox;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    dbHelper dbhelper;

    ArrayList<profiles> users;
    ArrayList<gamedata> games;
    profiles curUser;
    EditText emailET;
    EditText passwordET;
    Button toMenu;
    Button toRegister;
    TextView errorText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        dbhelper = new dbHelper(this);
        dbhelper.initAllTables();
        users = dbhelper.depackProfileTable();
        games = dbhelper.depackGameTable();
        setUI();
    }
    private void setUI()
    {
        emailET = findViewById(R.id.emailLoginET);
        passwordET = findViewById(R.id.passwordLoginET);
        errorText = findViewById(R.id.errortextLoginTV);
        toMenu = findViewById(R.id.LoginToMenuBTN);
        toMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attemptLogin();
            }
        });
        toRegister = findViewById(R.id.loginToRegisterBTN);
        toRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, RegisterPage.class);
                intent.putExtra("profileList", users);
                intent.putExtra("gameList", games);
                startActivity(intent);
            }
        });
    }
    private void attemptLogin()
    {
        boolean attemptFailed = true;
        String attemptEmail = emailET.getText().toString().trim();
        String attemptPassword = passwordET.getText().toString().trim();
        for (int i = 0; i < users.size(); i++) {
            if(attemptEmail.equals(users.get(i).getEmail()) && attemptPassword.equals(users.get(i).getPassword()))
            { // if login worked, go to hub with curent user as the login
                attemptFailed = false;
                curUser = users.get(i);
                Intent intent = new Intent(MainActivity.this, MenuPage.class);
                intent.putExtra("curUser", curUser);
                intent.putExtra("profileList", users);
                intent.putExtra("gameList", games);
                startActivity(intent);
            }
        }
        if(attemptFailed)
        {
            errorText.setText("LOGIN FAILED INCORRECT USERNAME OR PASSWORD!");
        }
    }
}