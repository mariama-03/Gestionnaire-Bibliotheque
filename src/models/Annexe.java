package models;
public class Annexe {

    // Les attributs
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
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getAdresse() {
        return adresse;
    }

    // Méthodes demandées
    public int getNombreExemplaires(int count) {
        return count;
    }

    // Affichage
    @Override
    public String toString() {
        return "Annexe [id=" + id + ", nom=" + nom + ", adresse=" + adresse + "]";
    }
}