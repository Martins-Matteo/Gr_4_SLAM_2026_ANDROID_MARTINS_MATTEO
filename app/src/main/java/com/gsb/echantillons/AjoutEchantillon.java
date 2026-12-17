package com.gsb.echantillons;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Écran « Ajout d'un échantillon » : on saisit un code, un libellé et un stock.
 * Pour l'instant, le bouton Ajouter affiche seulement ce qui a été saisi.
 * L'enregistrement dans la base SQLite sera ajouté à l'étape suivante.
 */
public class AjoutEchantillon extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.ajout_echantillon);
        // Évite que le contenu passe sous la barre d'état et la barre de navigation
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Barre du haut avec le titre de cet écran
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        setTitle(R.string.titre_ajout);

        // Récupération des éléments de l'écran (définis dans res/layout/ajout_echantillon.xml)
        EditText editTextCode = findViewById(R.id.ajoutEditTextCode);
        EditText editTextLib = findViewById(R.id.ajoutEditTextLib);
        EditText editTextStock = findViewById(R.id.ajoutEditTextStock);
        TextView textViewMessage = findViewById(R.id.ajoutTextViewMessage);
        Button buttonAjouter = findViewById(R.id.ajoutButtonAjouter);
        Button buttonQuitter = findViewById(R.id.ajoutButtonQuitter);

        // Bouton Ajouter : affiche « code, libellé, quantité » dans la zone de message
        buttonAjouter.setOnClickListener(v -> {
            String code = editTextCode.getText().toString();
            String libelle = editTextLib.getText().toString();
            String stock = editTextStock.getText().toString();
            textViewMessage.setText(code + ", " + libelle + ", " + stock);
        });

        // Bouton Quitter : ferme cet écran et revient à l'écran principal
        buttonQuitter.setOnClickListener(v -> finish());
    }
}
