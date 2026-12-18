package com.example.canpuslost;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddItemActivity extends AppCompatActivity {

    EditText etNom, etLieu, etDate, etDescription;
    RadioGroup rgType;
    RadioButton rbPerdu, rbTrouve;
    Button btnEnregistrer;

    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_add_item);

        etNom = findViewById(R.id.etNom);
        etLieu = findViewById(R.id.etLieu);
        etDate = findViewById(R.id.etDate);
        etDescription = findViewById(R.id.etDescription);

        rgType = findViewById(R.id.rgType);
        rbPerdu = findViewById(R.id.rbPerdu);
        rbTrouve = findViewById(R.id.rbTrouve);

        btnEnregistrer = findViewById(R.id.btnEnregistrer);

        dbHelper = new DatabaseHelper(this);

        btnEnregistrer.setOnClickListener(v -> {

            String nom = etNom.getText().toString().trim();
            String lieu = etLieu.getText().toString().trim();
            String date = etDate.getText().toString().trim();
            String description = etDescription.getText().toString().trim();

            String type = "";

            if (rbPerdu.isChecked()) {
                type = "Perdu";
            } else if (rbTrouve.isChecked()) {
                type = "Trouvé";
            }

            if (nom.isEmpty() || lieu.isEmpty() || date.isEmpty() || type.isEmpty()) {

                Toast.makeText(
                        AddItemActivity.this,
                        "Veuillez remplir les champs obligatoires",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Objet objet = new Objet(
                    nom,
                    type,
                    lieu,
                    date,
                    description
            );

            long resultat = dbHelper.ajouterObjet(objet);

            if (resultat != -1) {

                Toast.makeText(
                        AddItemActivity.this,
                        "Objet enregistré avec succès",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        AddItemActivity.this,
                        "Erreur lors de l'enregistrement",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}