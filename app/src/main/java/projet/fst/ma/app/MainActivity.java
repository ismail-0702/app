package projet.fst.ma.app;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import projet.fst.ma.app.classes.Etudiant;
import projet.fst.ma.app.service.EtudiantService;

public class MainActivity extends AppCompatActivity {

    private EditText nom, prenom, id;
    private Button add, rechercher, supprimer;
    private TextView res;
    private EtudiantService es;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation du service
        es = new EtudiantService(this);

        // Liaison des composants
        nom = findViewById(R.id.nom);
        prenom = findViewById(R.id.prenom);
        add = findViewById(R.id.bn);
        id = findViewById(R.id.id);
        rechercher = findViewById(R.id.load);
        supprimer = findViewById(R.id.delete);
        res = findViewById(R.id.res);

        // Action : Ajouter
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String n = nom.getText().toString().trim();
                String p = prenom.getText().toString().trim();

                if (!n.isEmpty() && !p.isEmpty()) {
                    es.create(new Etudiant(n, p));
                    nom.setText("");
                    prenom.setText("");
                    Toast.makeText(MainActivity.this, "Étudiant ajouté", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Champs vides !", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Action : Rechercher
        rechercher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String val = id.getText().toString().trim();
                if (val.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Saisir un ID", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    Etudiant e = es.findById(Integer.parseInt(val));
                    if (e != null) {
                        res.setText("Résultat : " + e.getNom() + " " + e.getPrenom());
                    } else {
                        res.setText("");
                        Toast.makeText(MainActivity.this, "Introuvable", Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "ID invalide", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Action : Supprimer
        supprimer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String val = id.getText().toString().trim();
                if (val.isEmpty()) return;

                try {
                    Etudiant e = es.findById(Integer.parseInt(val));
                    if (e != null) {
                        es.delete(e);
                        res.setText("");
                        id.setText("");
                        Toast.makeText(MainActivity.this, "Supprimé avec succès", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(MainActivity.this, "ID n'existe pas", Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "ID invalide", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}