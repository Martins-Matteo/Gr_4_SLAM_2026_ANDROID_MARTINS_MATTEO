package com.gsb.echantillons;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Écran principal de l'application (point d'entrée, déclaré MAIN/LAUNCHER dans AndroidManifest.xml).
 * Il permet d'ouvrir les trois autres écrans de deux façons : par les boutons ou par le menu.
 */
public class MainActivity extends AppCompatActivity {

    /**
     * Appelée par Android au lancement de l'écran : c'est le point de départ du code.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        // Affiche l'écran décrit dans res/layout/activity_main.xml
        setContentView(R.layout.activity_main);
        // Évite que le contenu passe sous la barre d'état et la barre de navigation
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // La barre du haut (fichier res/layout/barre_outils.xml) devient la barre d'actions de l'écran :
        // c'est elle qui affiche le titre et le bouton ⋮ du menu.
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Récupération des trois boutons de l'écran grâce à leur identifiant (android:id dans le XML)
        Button buttonAjout = findViewById(R.id.menuButtonAjoutEchantillon);
        Button buttonListe = findViewById(R.id.menuButtonListeEchantillons);
        Button buttonMaj = findViewById(R.id.menuButtonMajEchantillons);

        // Ce qui se passe quand on clique sur chaque bouton.
        // Pour l'instant : un message. À l'étape suivante, chaque bouton ouvrira son écran.
        buttonAjout.setOnClickListener(v -> afficherMessage("ouverture fenêtre Ajout !"));
        buttonListe.setOnClickListener(v -> afficherMessage("ouverture fenêtre Liste !"));
        buttonMaj.setOnClickListener(v -> afficherMessage("ouverture fenêtre Maj !"));
    }

    /**
     * Appelée par Android pour construire le menu (bouton ⋮ en haut à droite).
     * Le contenu du menu est décrit dans res/menu/main.xml.
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    /**
     * Appelée par Android quand on choisit une option du menu.
     * On regarde quel item a été choisi grâce à son identifiant.
     */
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.quitter) {
            finish(); // ferme l'écran, donc l'application
            return true;
        } else if (itemId == R.id.ajout) {
            afficherMessage("ouverture fenêtre Ajout !");
            return true;
        } else if (itemId == R.id.liste) {
            afficherMessage("ouverture fenêtre Liste !");
            return true;
        } else if (itemId == R.id.maj) {
            afficherMessage("ouverture fenêtre Maj !");
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * Affiche un petit message temporaire en bas de l'écran (un « Toast »).
     */
    private void afficherMessage(String message) {
        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
    }
}
