package com.example.canpuslost;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnAjouter, btnRechercher, btnJson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars =
                            insets.getInsets(
                                    WindowInsetsCompat.Type.systemBars()
                            );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        // Récupération des boutons depuis activity_main.xml
        btnAjouter = findViewById(R.id.btnAjouter);
        btnRechercher = findViewById(R.id.btnRechercher);
        btnJson = findViewById(R.id.btnJson);


        // Bouton Ajouter
        btnAjouter.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            AddItemActivity.class
                    );

            startActivity(intent);
        });


        // Bouton Rechercher
        btnRechercher.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            SearchActivity.class
                    );

            startActivity(intent);
        });

        // bouton json
        btnJson.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            JsonActivity.class
                    );

            startActivity(intent);

        });

    }
}