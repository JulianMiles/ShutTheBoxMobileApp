/// ======================
/// Author: Julian Miles
/// Date: 12/13/2026
/// Class: page the game is actually played on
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

import java.util.ArrayList;
import java.util.Random;

public class gamePage extends AppCompatActivity {
    ArrayList<profiles> users;
    ArrayList<gamedata> games;
    profiles curUser;
    dbHelper dbhelper;
    Button gb1;
    Button gb2;
    Button gb3;
    Button gb4;
    Button gb5;
    Button gb6;
    Button gb7;
    Button gb8;
    Button gb9;
    Button gb10;
    Button gb11;
    Button gb12;

    int score = 78;//78 is starting val
    int curRoll = 0;
    TextView r1;
    TextView r2;
    TextView scoreTV;
    TextView curRollTV;
    Button endGameButton;
    Button toMenuButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        users = (ArrayList<profiles>) getIntent().getSerializableExtra("profileList");
        games = (ArrayList<gamedata>) getIntent().getSerializableExtra("gameList");
        curUser = (profiles) getIntent().getSerializableExtra("curUser");

        setui();
        rollDice();
    }
    private void setui()
    {
        scoreTV = findViewById(R.id.gameScoreTV);
        curRollTV = findViewById(R.id.gameRollTV);
        r1 = findViewById(R.id.dice1TV);
        r2 = findViewById(R.id.dice2TV);
        ///=============================================================
        // there's probably a better way to do this, but idc right now
        gb1 = findViewById(R.id.gamebutton1);
        gb2 = findViewById(R.id.gamebutton2);
        gb3 = findViewById(R.id.gamebutton3);
        gb4 = findViewById(R.id.gamebutton4);
        gb5 = findViewById(R.id.gamebutton5);
        gb6 = findViewById(R.id.gamebutton6);
        gb7 = findViewById(R.id.gamebutton7);
        gb8 = findViewById(R.id.gamebutton8);
        gb9 = findViewById(R.id.gamebutton9);
        gb10 = findViewById(R.id.gamebutton10);
        gb11 = findViewById(R.id.gamebutton11);
        gb12 = findViewById(R.id.gamebutton12);
        gb1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameButtonPressed(1))
                {
                    gb1.setEnabled(false);
                }
            }
        });
        gb2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameButtonPressed(2))
                {
                    gb2.setEnabled(false);
                }
            }
        });
        gb3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameButtonPressed(3))
                {
                    gb3.setEnabled(false);
                }
            }
        });
        gb4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameButtonPressed(4))
                {
                    gb4.setEnabled(false);
                }
            }
        });
        gb5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameButtonPressed(5))
                {
                    gb5.setEnabled(false);
                }
            }
        });
        gb6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameButtonPressed(6))
                {
                    gb6.setEnabled(false);
                }
            }
        });
        gb7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameButtonPressed(7))
                {
                    gb7.setEnabled(false);
                }
            }
        });
        gb8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameButtonPressed(8))
                {
                    gb8.setEnabled(false);
                }
            }
        });
        gb9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameButtonPressed(9))
                {
                    gb9.setEnabled(false);
                }
            }
        });
        gb10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameButtonPressed(10))
                {
                    gb10.setEnabled(false);
                }
            }
        });
        gb11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameButtonPressed(11))
                {
                    gb11.setEnabled(false);
                }
            }
        });
        gb12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameButtonPressed(12))
                {
                    gb12.setEnabled(false);
                }
            }
        });
        ///=============================================================
        //end of gbs
        toMenuButton = findViewById(R.id.gameToMenuBTN);
        toMenuButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(gamePage.this, MenuPage.class);
                intent.putExtra("curUser", curUser);
                intent.putExtra("profileList", users);
                intent.putExtra("gameList", games);
                startActivity(intent);
            }
        });
        endGameButton = findViewById(R.id.endGameBTN);
        endGameButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                endGameButtonPressed();
            }
        });
    }
    private boolean gameButtonPressed(int i)
    { //when eny of the numbers are pressed...
        if(score >= i && curRoll >= i)
        {//if the move is valid
            score -= i;
            curRoll -=i;
            //adjust score and roll respectively
            scoreTV.setText("Score: " + score);
            curRollTV.setText("Roll: " + curRoll);
            // update text
            if (curRoll == 0)
            { //reroll if turn is over
                rollDice();//
            }
            return true;
            //tell the button the move was ok and it can turn off
        }
        // tell button it cant turn off
        return false;
    }
    private void endGameButtonPressed()
    { // aka reset the game to play again
        dbhelper = new dbHelper(this);
        gamedata newGame = new gamedata(games.size() + 1, score, curUser.getEmail());
        games.add(newGame);
        dbhelper.addGame(newGame);
        gb1.setEnabled(true);
        gb2.setEnabled(true);
        gb3.setEnabled(true);
        gb4.setEnabled(true);
        gb5.setEnabled(true);
        gb6.setEnabled(true);
        gb7.setEnabled(true);
        gb8.setEnabled(true);
        gb9.setEnabled(true);
        gb10.setEnabled(true);
        gb11.setEnabled(true);
        gb12.setEnabled(true);
        rollDice();
    }
    private void rollDice()
    {
        Random random = new Random();
        int roll1 = random.nextInt((6 - 1)+1) + 1;
        int roll2 = random.nextInt((6 - 1)+1) + 1;
        r1.setText(Integer.toString(roll1));
        r2.setText(Integer.toString(roll2));
        curRoll = 0;
        curRoll += roll1 + roll2;
        scoreTV.setText("Score: " + score);
        curRollTV.setText("Roll: " + curRoll);
    }
}