package com.example.appiagi2_26;

public class Ville {

    private String nom;
    private int imageResId;

    public Ville (String nom, int imageResId) {
        this.nom = nom;
        this.imageResId = imageResId;
    }

    public String getNom() {
        return nom;
    }
    public int getImageResId() {
        return imageResId;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }
    

}
