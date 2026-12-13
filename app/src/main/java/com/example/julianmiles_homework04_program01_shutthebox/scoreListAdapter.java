/// ======================
/// Author: Julian Miles
/// Date: 12/13/2026
/// Class: listadapter for the cells on the scores page
package com.example.julianmiles_homework04_program01_shutthebox;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class scoreListAdapter extends BaseAdapter {
    Context context;

    ArrayList<gamedata> games;
    ArrayList<profiles> users;

    public scoreListAdapter(Context c, ArrayList<gamedata> g, ArrayList<profiles> u)
    {
        context = c;
        games = g;
        users = u;
    }


    @Override
    public int getCount() {
        return games.size();
    }

    @Override
    public Object getItem(int position) {
        return games.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null)
        {
            LayoutInflater nInflater = (LayoutInflater) context.getSystemService(MainActivity.LAYOUT_INFLATER_SERVICE);
            convertView = nInflater.inflate(R.layout.scorelistviewcell, null);
        }
        //set the ui
        TextView nameTV = convertView.findViewById(R.id.scoreCellNameTV);
        TextView scoreTV = convertView.findViewById(R.id.scoreCellScoreTV);
        TextView idTV = convertView.findViewById(R.id.scoreCellIdTV);
        //get the text ready
        gamedata curGame = games.get(position);
        profiles player = getUser(curGame);
        //set the text
        nameTV.setText("Name: " + player.getFname()+ " " + player.getLname());
        scoreTV.setText("Score: "+curGame.getScore());
        idTV.setText("Id: " + curGame.getId());

        return convertView;
    }
    private profiles getUser(gamedata curGame)
    {
        for (int i = 0; i < users.size(); i++) {
            if(users.get(i).getEmail().toString().equals(curGame.getEmail().toString()))
            {
                return users.get(i);
            }
        }
        //this shouldn't happen, but if it does... oh well
        return null;
    }
}
