package com.example.canpuslost;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class SearchActivity extends AppCompatActivity {

    // Champ où l'utilisateur écrit le nom
    EditText etRecherche;

    // Bouton Rechercher
    Button btnRechercherObjet;

    // Liste qui affiche les objets
    ListView listObjets;

    DatabaseHelper dbHelper;

    ArrayList<Objet> listeObjets;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_search);


        // =====================================================
        // RÉCUPÉRATION DES ÉLÉMENTS XML
        // =====================================================

        etRecherche = findViewById(R.id.etRecherche);

        btnRechercherObjet =
                findViewById(R.id.btnRechercherObjet);

        listObjets =
                findViewById(R.id.listObjets);


        // =====================================================
        // CONNEXION À SQLITE
        // =====================================================

        dbHelper = new DatabaseHelper(this);


        // =====================================================
        // AFFICHER TOUS LES OBJETS AU DÉBUT
        // =====================================================

        listeObjets = dbHelper.getAllObjets();

        afficherObjets(listeObjets);


        // =====================================================
        // RECHERCHE
        // =====================================================

        btnRechercherObjet.setOnClickListener(v -> {

            // Récupérer ce que l'utilisateur a écrit
            String recherche =
                    etRecherche
                            .getText()
                            .toString()
                            .trim();


            // Si le champ est vide
            if (recherche.isEmpty()) {

                // On affiche tous les objets
                listeObjets =
                        dbHelper.getAllObjets();

                afficherObjets(listeObjets);

            } else {

                // Rechercher dans SQLite
                listeObjets =
                        dbHelper.rechercherObjet(recherche);


                // Si aucun objet trouvé
                if (listeObjets.isEmpty()) {

                    Toast.makeText(
                            SearchActivity.this,
                            "Aucun objet trouvé",
                            Toast.LENGTH_SHORT
                    ).show();
                }


                // Afficher le résultat
                afficherObjets(listeObjets);
            }

        });


        // =====================================================
        // SUPPRESSION AVEC APPUI LONG
        // =====================================================

        listObjets.setOnItemLongClickListener(
                (parent, view, position, id) -> {

                    Objet objetSelectionne =
                            listeObjets.get(position);


                    new AlertDialog.Builder(SearchActivity.this)

                            .setTitle("Supprimer l'objet")

                            .setMessage(
                                    "Voulez-vous supprimer : "
                                            + objetSelectionne.getNom()
                                            + " ?"
                            )


                            .setPositiveButton(
                                    "Oui",
                                    (dialog, which) -> {

                                        int resultat =
                                                dbHelper.supprimerObjet(
                                                        objetSelectionne.getId()
                                                );


                                        if (resultat > 0) {

                                            Toast.makeText(
                                                    SearchActivity.this,
                                                    "Objet supprimé",
                                                    Toast.LENGTH_SHORT
                                            ).show();


                                            // Réafficher tous les objets
                                            listeObjets =
                                                    dbHelper.getAllObjets();

                                            afficherObjets(
                                                    listeObjets
                                            );

                                        } else {

                                            Toast.makeText(
                                                    SearchActivity.this,
                                                    "Erreur lors de la suppression",
                                                    Toast.LENGTH_SHORT
                                            ).show();
                                        }

                                    }
                            )


                            .setNegativeButton(
                                    "Non",
                                    null
                            )

                            .show();


                    return true;
                }
        );
    }


    // =====================================================
    // AFFICHER UNE LISTE D'OBJETS
    // =====================================================

    private void afficherObjets(
            ArrayList<Objet> objets
    ) {

        ArrayList<String> affichage =
                new ArrayList<>();


        for (Objet objet : objets) {

            String texte =
                    objet.getNom()
                            + "\n"
                            + objet.getType()
                            + " - "
                            + objet.getLieu()
                            + "\n"
                            + objet.getDate();


            affichage.add(texte);
        }


        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        affichage
                );


        listObjets.setAdapter(adapter);
    }
}