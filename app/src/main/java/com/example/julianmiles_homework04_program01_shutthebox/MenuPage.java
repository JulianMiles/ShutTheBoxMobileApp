/// ======================
/// Author: Julian Miles
/// Date: 12/13/2026
/// Class: hub page, leads to score & play & login
package com.example.julianmiles_homework04_program01_shutthebox;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.badge.BadgeUtils;

import java.util.ArrayList;

public class MenuPage extends AppCompatActivity {
    ArrayList<profiles> users;
    ArrayList<gamedata> games;
    profiles curUser;
    TextView hiUser;
    Button toLogin;
    Button toPlay;
    Button toScores;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        users = (ArrayList<profiles>) getIntent().getSerializableExtra("profileList");
        games = (ArrayList<gamedata>) getIntent().getSerializableExtra("gameList");
        curUser = (profiles) getIntent().getSerializableExtra("curUser");
        setUi();
    }
    private void setUi()
    {
        hiUser = findViewById(R.id.hiMsgMenuTV);
        hiUser.setText("Hi, " + curUser.getFname() + " " + curUser.getLname() + "!");
        toLogin = findViewById(R.id.menuToLoginBTN);
        toLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuPage.this, MainActivity.class);
                startActivity(intent);
            }
        });
        toScores = findViewById(R.id.menuToScoreBTN);
        toScores.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuPage.this, scoreboardPage.class);
                intent.putExtra("curUser", curUser);
                intent.putExtra("profileList", users);
                intent.putExtra("gameList", games);
                startActivity(intent);
            }
        });
        toPlay = findViewById(R.id.menuToPlayBTN);
        toPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuPage.this, gamePage.class);
                intent.putExtra("curUser", curUser);
                intent.putExtra("profileList", users);
                intent.putExtra("gameList", games);
                startActivity(intent);
            }
        });



    }
}