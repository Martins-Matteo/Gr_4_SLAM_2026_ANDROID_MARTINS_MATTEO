package com.gsb.echantillons;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;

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

        // Ce qui se passe quand on clique sur chaque bouton : on ouvre l'écran correspondant
        buttonAjout.setOnClickListener(v -> ouvrirEcran(AjoutEchantillon.class));
        buttonListe.setOnClickListener(v -> ouvrirEcran(ListeEchantillons.class));
        buttonMaj.setOnClickListener(v -> ouvrirEcran(MajEchantillon.class));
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
            ouvrirEcran(AjoutEchantillon.class);
            return true;
        } else if (itemId == R.id.liste) {
            ouvrirEcran(ListeEchantillons.class);
            return true;
        } else if (itemId == R.id.maj) {
            ouvrirEcran(MajEchantillon.class);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * Ouvre un autre écran (une « sous-activité »).
     * Un Intent est une demande faite à Android : « ouvre l'écran de cette classe ».
     * L'écran principal reste en dessous : quand le sous-écran se ferme (finish()), on revient ici.
     */
    private void ouvrirEcran(Class<?> ecran) {
        Intent intent = new Intent(this, ecran);
        startActivity(intent);
    }
}
