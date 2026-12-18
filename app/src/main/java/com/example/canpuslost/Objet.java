package com.example.canpuslost;

public class Objet {

    private int id;
    private String nom;
    private String type;
    private String lieu;
    private String date;
    private String description;


    public Objet() {
    }


    public Objet(int id, String nom, String type,
                 String lieu, String date, String description) {

        this.id = id;
        this.nom = nom;
        this.type = type;
        this.lieu = lieu;
        this.date = date;
        this.description = description;
    }


    public Objet(String nom, String type,
                 String lieu, String date, String description) {

        this.nom = nom;
        this.type = type;
        this.lieu = lieu;
        this.date = date;
        this.description = description;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }


    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }


    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}