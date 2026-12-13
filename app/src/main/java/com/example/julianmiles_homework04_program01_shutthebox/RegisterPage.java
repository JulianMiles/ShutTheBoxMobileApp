/// ======================
/// Author: Julian Miles
/// Date: 12/13/2026
/// Class: page used to add a new user to the db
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

public class RegisterPage extends AppCompatActivity {

    ArrayList<profiles> users;
    ArrayList<gamedata> games;
    profiles curUser;
    EditText emailText;
    EditText fnameText;
    EditText lnameText;
    EditText passwordText;
    Button registerButton;
    Button returnButton;
    TextView errorText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        users = (ArrayList<profiles>) getIntent().getSerializableExtra("profileList");
        games = (ArrayList<gamedata>) getIntent().getSerializableExtra("gamesList");
        setUi();
    }
    private void setUi()
    {
        emailText=findViewById(R.id.emailRegisterET);
        fnameText=findViewById(R.id.fnameRegisterET);
        lnameText=findViewById(R.id.lnameRegisterET);
        passwordText=findViewById(R.id.passwordRegisterET);
        errorText= findViewById(R.id.errortextRegisterTV);
        registerButton = findViewById(R.id.registerToMenuBTN);
        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attemptRegister();
            }
        });
        returnButton = findViewById(R.id.registerToLoginBTN);
        returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RegisterPage.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
    private void attemptRegister()
    {
        if(!emailText.getText().toString().trim().equals("") && !fnameText.getText().toString().trim().equals("") && !lnameText.getText().toString().trim().equals("") && !passwordText.getText().toString().trim().equals(""))
        {
            profiles newUser = new profiles(emailText.getText().toString().trim(), fnameText.getText().toString().trim(), lnameText.getText().toString().trim(), passwordText.getText().toString().trim());
            for (int i = 0; i < users.size(); i++) {
                if(newUser.getEmail().toString().trim().equals(users.get(i).getEmail()))
                {
                    errorText.setText("THIS EMAIL HAS ALREADY BEEN USED");
                    return;
                }
            }
            curUser = newUser;
            users.add(newUser);
            dbHelper dbhelper = new dbHelper(this);;
            dbhelper.addUser(newUser);

            Intent intent = new Intent(RegisterPage.this, MenuPage.class);
            intent.putExtra("curUser", curUser);
            intent.putExtra("profileList", users);
            intent.putExtra("gamelist", games);
            startActivity(intent);
        } else {
            errorText.setText("PLEASE FILL ALL FIELDS");
        }
    }
}