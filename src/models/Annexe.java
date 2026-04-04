package models;

public class Annexe {

    private int id;
    private String nom;
    private String adresse;

    // Constructeur
    public Annexe(int id, String nom, String adresse) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
    }

    // Getters
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getAdresse() { return adresse; }

    // Méthode manquante : getExemplairesDisponibles()
    public int getExemplairesDisponibles(int nbDisponibles) {
        return nbDisponibles;
    }

    // Méthode corrigée : getNombreExemplaires()
    public int getNombreExemplaires(int total) {
        return total;
    }

    @Override
    public String toString() {
        return "Annexe [id=" + id + ", nom=" + nom + ", adresse=" + adresse + "]";
    }
}