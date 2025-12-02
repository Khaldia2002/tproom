package com.example.roomtp.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface UtilisateurDao {
    @Query("SELECT * FROM utilisateurs")
    List<Utilisateur> getAllUtilisateurs();

    @Insert
    void insererUtilisateur(Utilisateur utilisateur);

    @Delete
    void supprimerUtilisateur(Utilisateur utilisateur);
}
