package com.gsb.echantillons;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Écran « Mise à jour du stock » : on saisit un code et une quantité,
 * puis on retire (Supprimer) ou on ajoute (Ajouter) cette quantité au stock.
 * Pour l'instant, les boutons affichent seulement un message.
 * La mise à jour dans la base SQLite sera ajoutée à l'étape suivante.
 */
public class MajEchantillon extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.maj_echantillon);
        // Évite que le contenu passe sous la barre d'état et la barre de navigation
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Barre du haut avec le titre de cet écran
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        setTitle(R.string.titre_maj);

        TextView textViewMessage = findViewById(R.id.majTextViewMessage);
        Button buttonSupprimer = findViewById(R.id.majButtonSupprimer);
        Button buttonAjouter = findViewById(R.id.majButtonAjouter);
        Button buttonQuitter = findViewById(R.id.majButtonQuitter);

        buttonSupprimer.setOnClickListener(v -> textViewMessage.setText("quantité supprimée"));
        buttonAjouter.setOnClickListener(v -> textViewMessage.setText("quantité ajoutée"));

        // Bouton Quitter : ferme cet écran et revient à l'écran principal
        buttonQuitter.setOnClickListener(v -> finish());
    }
}
