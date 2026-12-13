/// ======================
/// Author: Julian Miles
/// Date: 12/13/2026
/// Class: Page to view and sort all scores
package com.example.julianmiles_homework04_program01_shutthebox;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class scoreboardPage extends AppCompatActivity {
    ArrayList<profiles> users;
    ArrayList<gamedata> games;
    profiles curUser;
    EditText filterET;
    ListView scoreboard;
    Button searchButton;
    Button returnButton;
    ArrayList<gamedata> filteredList;
    scoreListAdapter slAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_scoreboard_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        users = (ArrayList<profiles>) getIntent().getSerializableExtra("profileList");
        games = (ArrayList<gamedata>) getIntent().getSerializableExtra("gameList");
        curUser = (profiles) getIntent().getSerializableExtra("curUser");
        filteredList = new ArrayList<>(games);

        setUi();
    }
    private void setUi()
    {
        scoreboard = findViewById(R.id.scoreboardScoreboardLV);
        slAdapter = new scoreListAdapter(this, filteredList, users);
        scoreboard.setAdapter(slAdapter);
        filterET = findViewById(R.id.filterScoreboardET);
        scoreboard = findViewById(R.id.scoreboardScoreboardLV);
        searchButton = findViewById(R.id.searchScoreboardBTN);
        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setFilter();
            }
        });
        returnButton = findViewById(R.id.scoreToMenuBTN);
        returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(scoreboardPage.this, MenuPage.class);
                intent.putExtra("curUser", curUser);
                intent.putExtra("profileList", users);
                intent.putExtra("gameList", games);
                startActivity(intent);
            }
        });
    }
    private void setFilter()
    {
        filteredList.clear();
        String filter = filterET.getText().toString().trim();
        // need at least 3 filter methods
        // 'id=(int)' // see the specific game
        // 'int' score
        // 'int'-'int' range
        // 'string' fname &or lname
        String[] splitHolder = null;
        ArrayList<String> key = new ArrayList<>();

        splitHolder = filter.split("=", 2);//
        if(splitHolder.length == 2)
        {//if there is 2 parts // valid criteria for id sort aka return id
            try {
                int id = Integer.parseInt(splitHolder[1]);
                if(games.size() > id && id > 0)
                {
                    filteredList.add(games.get(id - 1));
                }
            } catch (NumberFormatException e) {}
        }
        splitHolder = filter.split("-", 2);
        if(splitHolder.length == 2)
        {//if there is 2 parts // valid criteria for score sort
            try {
                int lowerBound = Integer.parseInt(splitHolder[0]);
                int upperBound = Integer.parseInt(splitHolder[1]);
                for (int i = 0; i < games.size(); i++) {
                    if(upperBound > games.get(i).getScore() && lowerBound < games.get(i).getScore())
                    {// if between bounds
                        filteredList.add(games.get(i));
                    }
                }
            } catch (NumberFormatException e) {}
        }
        try {
            int score = Integer.parseInt(filter);
            for (int i = 0; i < games.size(); i++) {
                if(score == games.get(i).getScore())
                {// if between bounds
                    filteredList.add(games.get(i));
                }
            }
        } catch (NumberFormatException e) {}
        for (int i = 0; i < users.size(); i++) { // make a key of emails to match the gameslist
            if(filter.equals(users.get(i).getFname()) || filter.equals(users.get(i).getLname()))
            {// if name matches add to key
                key.add(users.get(i).getEmail());
            }
        }
        for (int i = 0; i < games.size(); i++) {
            for (int j = 0; j < key.size(); j++) {
                if(key.get(j).equals(games.get(i).getEmail()))
                {
                    filteredList.add(games.get(i));
                }
            }
        }
        slAdapter.notifyDataSetChanged();
    }

}