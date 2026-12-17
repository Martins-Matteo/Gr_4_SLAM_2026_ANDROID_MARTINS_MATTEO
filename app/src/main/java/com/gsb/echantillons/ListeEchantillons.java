package com.gsb.echantillons;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Écran « Liste des échantillons ».
 * Pour l'instant la liste est vide : elle sera remplie avec la base SQLite à l'étape suivante.
 */
public class ListeEchantillons extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.liste_echantillons);
        // Évite que le contenu passe sous la barre d'état et la barre de navigation
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Barre du haut avec le titre de cet écran
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        setTitle(R.string.titre_liste);

        // La ListView affiche automatiquement le texte « Aucun échantillon » quand elle est vide
        ListView listView = findViewById(R.id.listeListViewEchantillon);
        listView.setEmptyView(findViewById(R.id.listeTextViewVide));

        // Bouton Quitter : ferme cet écran et revient à l'écran principal
        Button buttonQuitter = findViewById(R.id.listeButtonQuitter);
        buttonQuitter.setOnClickListener(v -> finish());
    }
}
