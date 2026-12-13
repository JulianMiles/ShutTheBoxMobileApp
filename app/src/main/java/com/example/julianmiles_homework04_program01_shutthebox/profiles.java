/// ======================
/// Author: Julian Miles
/// Date: 12/13/2026
/// Class: holds all data for a user
package com.example.julianmiles_homework04_program01_shutthebox;

import java.io.Serializable;

public class profiles implements Serializable {
    String email;
    String fname;
    String lname;
    String password;
    public profiles(String e, String f, String l, String p)
    {
        email = e;
        fname = f;
        lname = l;
        password = p;
    }
    public String getEmail()
    {
        return email;
    }
    public String getFname()
    {
        return fname;
    }
    public String getLname()
    {
        return lname;
    }
    public String getPassword()
    {
        return password;
    }


}
