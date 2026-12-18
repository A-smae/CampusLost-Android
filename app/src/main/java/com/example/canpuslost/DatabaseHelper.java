package com.example.canpuslost;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Nom de la base de données
    private static final String DATABASE_NAME = "campus_lost.db";

    // Version de la base
    private static final int DATABASE_VERSION = 1;


    // Nom de la table
    public static final String TABLE_OBJETS = "objets";


    // Colonnes de la table
    public static final String COL_ID = "id";
    public static final String COL_NOM = "nom";
    public static final String COL_TYPE = "type";
    public static final String COL_LIEU = "lieu";
    public static final String COL_DATE = "date";
    public static final String COL_DESCRIPTION = "description";


    // Constructeur
    public DatabaseHelper(Context context) {

        super(
                context,
                DATABASE_NAME,
                null,
                DATABASE_VERSION
        );
    }


    // Création de la table
    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable =
                "CREATE TABLE " + TABLE_OBJETS + " (" +
                        COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_NOM + " TEXT, " +
                        COL_TYPE + " TEXT, " +
                        COL_LIEU + " TEXT, " +
                        COL_DATE + " TEXT, " +
                        COL_DESCRIPTION + " TEXT" +
                        ")";

        db.execSQL(createTable);
    }


    // Mise à jour de la base
    @Override
    public void onUpgrade(
            SQLiteDatabase db,
            int oldVersion,
            int newVersion
    ) {

        db.execSQL(
                "DROP TABLE IF EXISTS " + TABLE_OBJETS
        );

        onCreate(db);
    }


    // =========================================================
    // AJOUTER UN OBJET
    // =========================================================

    public long ajouterObjet(Objet objet) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put(
                COL_NOM,
                objet.getNom()
        );

        values.put(
                COL_TYPE,
                objet.getType()
        );

        values.put(
                COL_LIEU,
                objet.getLieu()
        );

        values.put(
                COL_DATE,
                objet.getDate()
        );

        values.put(
                COL_DESCRIPTION,
                objet.getDescription()
        );


        long resultat =
                db.insert(
                        TABLE_OBJETS,
                        null,
                        values
                );

        db.close();

        return resultat;
    }


    // =========================================================
    // RÉCUPÉRER TOUS LES OBJETS
    // =========================================================

    public ArrayList<Objet> getAllObjets() {

        ArrayList<Objet> listeObjets =
                new ArrayList<>();

        SQLiteDatabase db =
                this.getReadableDatabase();


        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_OBJETS,
                null
        );


        if (cursor.moveToFirst()) {

            do {

                Objet objet =
                        new Objet();


                objet.setId(
                        cursor.getInt(
                                cursor.getColumnIndexOrThrow(
                                        COL_ID
                                )
                        )
                );


                objet.setNom(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        COL_NOM
                                )
                        )
                );


                objet.setType(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        COL_TYPE
                                )
                        )
                );


                objet.setLieu(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        COL_LIEU
                                )
                        )
                );


                objet.setDate(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        COL_DATE
                                )
                        )
                );


                objet.setDescription(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        COL_DESCRIPTION
                                )
                        )
                );


                listeObjets.add(objet);

            } while (cursor.moveToNext());
        }


        cursor.close();
        db.close();

        return listeObjets;
    }


    // =========================================================
    // RECHERCHER UN OBJET PAR SON NOM
    // =========================================================

    public ArrayList<Objet> rechercherObjet(
            String recherche
    ) {

        ArrayList<Objet> listeObjets =
                new ArrayList<>();


        SQLiteDatabase db =
                this.getReadableDatabase();


        Cursor cursor = db.rawQuery(

                "SELECT * FROM "
                        + TABLE_OBJETS
                        + " WHERE "
                        + COL_NOM
                        + " LIKE ?",

                new String[]{
                        "%" + recherche + "%"
                }
        );


        if (cursor.moveToFirst()) {

            do {

                Objet objet =
                        new Objet();


                objet.setId(
                        cursor.getInt(
                                cursor.getColumnIndexOrThrow(
                                        COL_ID
                                )
                        )
                );


                objet.setNom(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        COL_NOM
                                )
                        )
                );


                objet.setType(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        COL_TYPE
                                )
                        )
                );


                objet.setLieu(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        COL_LIEU
                                )
                        )
                );


                objet.setDate(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        COL_DATE
                                )
                        )
                );


                objet.setDescription(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        COL_DESCRIPTION
                                )
                        )
                );


                listeObjets.add(objet);

            } while (cursor.moveToNext());
        }


        cursor.close();
        db.close();

        return listeObjets;
    }
    public int supprimerObjet(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int resultat = db.delete(
                TABLE_OBJETS,
                COL_ID + " = ?",
                new String[]{String.valueOf(id)}
        );

        db.close();

        return resultat;
    }

}