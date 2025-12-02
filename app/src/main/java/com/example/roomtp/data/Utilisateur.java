package com.example.roomtp.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "utilisateurs")
public class Utilisateur {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String nom;
    public String email;

    public Utilisateur(String nom, String email) {
        this.nom = nom;
        this.email = email;
    }
}
