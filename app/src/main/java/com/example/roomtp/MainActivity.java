package com.example.roomtp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.roomtp.data.AppDatabase;
import com.example.roomtp.data.Utilisateur;
import com.example.roomtp.data.UtilisateurDao;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private UtilisateurDao utilisateurDao;
    private TextView tvStatus;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvStatus = findViewById(R.id.tvStatus);

        AppDatabase db = AppDatabase.getInstance(getApplicationContext());
        utilisateurDao = db.utilisateurDao();

        Utilisateur utilisateur = new Utilisateur("Amina Bensalem", "amina.bensalem@esi.dz");

        executorService.execute(() -> {
            updateStatus("Inserting user...");
            utilisateurDao.insererUtilisateur(utilisateur);
            updateStatus("User inserted: " + utilisateur.nom);

            updateStatus("Reading users...");
            List<Utilisateur> liste = utilisateurDao.getAllUtilisateurs();
            updateStatus("Users found: " + liste.size());
            for (Utilisateur u : liste) {
                updateStatus(" - " + u.nom + " (" + u.email + ")");
            }

            updateStatus("Deleting users...");
            for (Utilisateur u : liste) {
                utilisateurDao.supprimerUtilisateur(u);
            }
            updateStatus("All users deleted.");
            
            // Verify deletion
            List<Utilisateur> emptyList = utilisateurDao.getAllUtilisateurs();
            updateStatus("Final count: " + emptyList.size());
        });
    }

    private void updateStatus(String message) {
        runOnUiThread(() -> tvStatus.append("\n" + message));
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdown();
    }
}
