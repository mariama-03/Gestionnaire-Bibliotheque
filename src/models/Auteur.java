package models;

public class Auteur {
    private int id;
    private String nom;
    private String prenom;
    private String nationalite;
    private String biographie;

    public Auteur(int id, String nom, String prenom, String nationalite, String biographie) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.nationalite = nationalite;
        this.biographie = biographie;
    }

    public Auteur(String nom, String prenom, String nationalite, String biographie) {
        this.nom         = nom;
        this.prenom      = prenom;
        this.nationalite = nationalite;
        this.biographie  = biographie;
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

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public String getBiographie() {
        return biographie;
    }
    
    public void setBiographie(String biographie) {
        this.biographie = biographie;
    }
    
    public String toString() {
        return String.format("[Auteur #%d] %s %s (%s)", id, prenom, nom, nationalite);
    }
}
