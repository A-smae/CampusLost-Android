package com.example.canpuslost;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.OutputStream;
import java.util.ArrayList;

public class JsonActivity extends AppCompatActivity {

    TextView tvJson;

    Button btnGenererJson;
    Button btnExporterJson;

    DatabaseHelper dbHelper;

    String jsonFinal = "";


    // Permet de récupérer l'emplacement choisi
    // par l'utilisateur pour enregistrer le fichier
    ActivityResultLauncher<Intent> createFileLauncher;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_json);


        // Liaison avec XML
        tvJson = findViewById(R.id.tvJson);

        btnGenererJson =
                findViewById(R.id.btnGenererJson);

        btnExporterJson =
                findViewById(R.id.btnExporterJson);


        // Base SQLite
        dbHelper =
                new DatabaseHelper(this);


        // =====================================================
        // RÉCUPÉRATION DU FICHIER CHOISI PAR L'UTILISATEUR
        // =====================================================

        createFileLauncher =
                registerForActivityResult(
                        new ActivityResultContracts.StartActivityForResult(),

                        result -> {

                            if (result.getResultCode() == RESULT_OK
                                    && result.getData() != null) {

                                Uri uri =
                                        result.getData().getData();

                                enregistrerJsonDansFichier(uri);
                            }
                        }
                );


        // =====================================================
        // GÉNÉRER ET AFFICHER LE JSON
        // =====================================================

        btnGenererJson.setOnClickListener(v -> {

            jsonFinal = genererJson();

            tvJson.setText(jsonFinal);

        });


        // =====================================================
        // EXPORTER LE JSON
        // =====================================================

        btnExporterJson.setOnClickListener(v -> {

            // On génère le JSON
            jsonFinal = genererJson();


            // Vérification
            if (jsonFinal.isEmpty()) {

                Toast.makeText(
                        JsonActivity.this,
                        "Aucune donnée à exporter",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }


            // Ouvrir la fenêtre permettant
            // de choisir où enregistrer le fichier
            Intent intent =
                    new Intent(Intent.ACTION_CREATE_DOCUMENT);


            intent.addCategory(
                    Intent.CATEGORY_OPENABLE
            );


            // Type du fichier
            intent.setType(
                    "application/json"
            );


            // Nom proposé
            intent.putExtra(
                    Intent.EXTRA_TITLE,
                    "campus_lost.json"
            );


            createFileLauncher.launch(intent);

        });

    }


    // =====================================================
    // TRANSFORMER SQLITE EN JSON
    // =====================================================

    private String genererJson() {

        ArrayList<Objet> listeObjets =
                dbHelper.getAllObjets();


        JSONArray tableauJson =
                new JSONArray();


        try {

            for (Objet objet : listeObjets) {

                JSONObject objetJson =
                        new JSONObject();


                objetJson.put(
                        "id",
                        objet.getId()
                );


                objetJson.put(
                        "nom",
                        objet.getNom()
                );


                objetJson.put(
                        "type",
                        objet.getType()
                );


                objetJson.put(
                        "lieu",
                        objet.getLieu()
                );


                objetJson.put(
                        "date",
                        objet.getDate()
                );


                objetJson.put(
                        "description",
                        objet.getDescription()
                );


                tableauJson.put(
                        objetJson
                );
            }


            return tableauJson.toString(4);


        } catch (JSONException e) {

            Toast.makeText(
                    JsonActivity.this,
                    "Erreur lors de la conversion JSON",
                    Toast.LENGTH_SHORT
            ).show();


            return "";
        }
    }


    // =====================================================
    // ENREGISTRER LE JSON DANS LE FICHIER
    // =====================================================

    private void enregistrerJsonDansFichier(
            Uri uri
    ) {

        try {

            OutputStream outputStream =
                    getContentResolver()
                            .openOutputStream(uri);


            if (outputStream != null) {

                outputStream.write(
                        jsonFinal.getBytes()
                );


                outputStream.close();


                Toast.makeText(
                        JsonActivity.this,
                        "Fichier JSON exporté avec succès",
                        Toast.LENGTH_LONG
                ).show();
            }


        } catch (Exception e) {

            Toast.makeText(
                    JsonActivity.this,
                    "Erreur lors de l'export",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}