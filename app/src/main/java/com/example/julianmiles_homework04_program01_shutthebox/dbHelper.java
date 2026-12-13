/// ======================
/// Author: Julian Miles
/// Date: 12/13/2026
/// Class: db helper, manages the db
package com.example.julianmiles_homework04_program01_shutthebox;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;

public class dbHelper extends SQLiteOpenHelper
{
    private static final String database_name = "game.db";
    private static final String users_table_name = "users";
    private static final String games_table_name = "games";

    public dbHelper(Context context)
    {//create db
        super(context, database_name,null, 2);
        // version 1 had typo collumn lanme instead of lname
    }
    @Override
    public void onCreate(SQLiteDatabase db)
    {
        //create tables
        db.execSQL("CREATE TABLE " + users_table_name + " ( email varchar(50) primary key not null, fname varchar(50), lname varchar(50), password varchar(50));");
        db.execSQL("CREATE TABLE " + games_table_name + " ( matchId integer primary key autoincrement not null, score integer, email varchar(50),foreign key(email) references "+ users_table_name + " (email));");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        db.execSQL("DROP TABLE IF EXISTS " + users_table_name + ";");
        db.execSQL("DROP TABLE IF EXISTS " + games_table_name + ";");
        onCreate(db);
    }
    public int countRecordsFromTable(String tableName)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        int numRows = (int) DatabaseUtils.queryNumEntries(db, tableName);
        db.close();
        return numRows;
    }
    public void initAllTables()
    { //initialize tables, error checking is automaticaly done in these functions
        initUsers();
        initGames();
    }
    private void initUsers()
    { //give the usertable starter info
        if(countRecordsFromTable(users_table_name) == 0)
        {
            SQLiteDatabase db = this.getWritableDatabase();// ------------------------------------ yes i made all the dummy passwords 1234
            db.execSQL("INSERT INTO " + users_table_name + " (email,fname,lname,password) VALUES ('UserNo1@email', 'David', 'Smith', '1234')");
            db.execSQL("INSERT INTO " + users_table_name + " (email,fname,lname,password) VALUES ('UserNo2@email', 'Arty', 'Bruor', '1234')");
            db.execSQL("INSERT INTO " + users_table_name + " (email,fname,lname,password) VALUES ('UserNo3@email', 'Julian', 'Miles', '1234')");
            db.execSQL("INSERT INTO " + users_table_name + " (email,fname,lname,password) VALUES ('UserNo4@email', 'Ash', 'Thompson', '1234')");
            db.close();
        }
    }
    private void initGames()
    {//give the gametable starter info
        if(countRecordsFromTable(games_table_name) == 0)
        {
            SQLiteDatabase db = this.getWritableDatabase();
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (0, 'UserNo1@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (5, 'UserNo1@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (6, 'UserNo1@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (3, 'UserNo1@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (10, 'UserNo2@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (16, 'UserNo2@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (12, 'UserNo2@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (4, 'UserNo2@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (38, 'UserNo3@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (34, 'UserNo3@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (0, 'UserNo3@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (31, 'UserNo3@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (21, 'UserNo4@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (23, 'UserNo4@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (0, 'UserNo4@email')");
            db.execSQL("INSERT INTO " + games_table_name + " (score,email) VALUES (35, 'UserNo4@email')");
            db.close();
        }
    }
    public ArrayList<profiles> depackProfileTable()
    {
        ArrayList<profiles> list= new ArrayList<>();
        profiles addProfile;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor =db.rawQuery("SELECT email, fname, lname, password FROM " + users_table_name, null);
        cursor.moveToFirst();//give starting point
        for (int i = 0; i < DatabaseUtils.queryNumEntries(db, users_table_name); i++)
        {//for the number of majors
            String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));
            String fname = cursor.getString(cursor.getColumnIndexOrThrow("fname"));
            String lname = cursor.getString(cursor.getColumnIndexOrThrow("lname"));
            String password = cursor.getString(cursor.getColumnIndexOrThrow("password"));
            addProfile = new profiles(email,fname,lname,password);
            list.add(addProfile);
            cursor.moveToNext();
        }
        cursor.close();
        db.close();
        return list;
    }
    public ArrayList<gamedata> depackGameTable()
    {
        ArrayList<gamedata> list= new ArrayList<>();
        gamedata addGame;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor =db.rawQuery("SELECT matchId, score, email FROM " + games_table_name, null);
        cursor.moveToFirst();//give starting point
        for (int i = 0; i < DatabaseUtils.queryNumEntries(db, games_table_name); i++)
        {//for the number of majors
            int matchId = cursor.getInt(cursor.getColumnIndexOrThrow("matchId"));
            int score = cursor.getInt(cursor.getColumnIndexOrThrow("score"));
            String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));
            addGame = new gamedata(matchId,score,email);
            list.add(addGame);
            cursor.moveToNext();
        }
        cursor.close();
        db.close();
        return list;
    }
    public void addUser(profiles newUser)
    {// ASSUMES ERROR CHECKING HAS BEEN DONE = ERROR CHECK BEFORE CALLING THIS
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("email", newUser.getEmail());
        values.put("fname", newUser.getFname());
        values.put("lname", newUser.getLname());
        values.put("password", newUser.password);
        long result = db.insert(users_table_name, null, values);
        Log.d("DATABASE", "Insert result: " + result);
        db.close();
    }
    public void addGame(gamedata newGame)
    {// ASSUMES ERROR CHECKING HAS BEEN DONE = ERROR CHECK BEFORE CALLING THIS
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        // id is autoincrement
        values.put("score", newGame.getScore());
        values.put("email", newGame.getEmail());
        long result = db.insert(games_table_name, null, values);
        Log.d("DATABASE", "Insert result: " + result);
        db.close();
    }
}

