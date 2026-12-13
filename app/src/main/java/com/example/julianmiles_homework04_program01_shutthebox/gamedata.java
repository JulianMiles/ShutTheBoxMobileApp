/// ======================
/// Author: Julian Miles
/// Date: 12/13/2026
/// Class: holds all data for a game
package com.example.julianmiles_homework04_program01_shutthebox;

import java.io.Serializable;

public class gamedata implements Serializable
{
    int id;
    int score;
    String email;
    public gamedata(int i, int s, String e)
    {
        id = i;
        score = s;
        email = e;
    }
    public int getId()
    {
        return id;
    }
    public int getScore()
    {
        return score;
    }
    public String getEmail()
    {
        return email;
    }
}
