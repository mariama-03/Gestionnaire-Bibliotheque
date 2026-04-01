package models;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Membre {
    private String prenom;
    private String nom;
    private int id;
    private Double soldeAmende;
    private List<Emprunt> empruntsEnCours; 
    private Date dateInscription;



public boolean peutEmprunter() {
    return soldeAmende == 0 && empruntsEnCours.size() < 3;

}

public void ajouterAmende(Double montant) {
    soldeAmende  += montant;
}

public void payerAmende(Double montant) {
    soldeAmende -= montant;
}

public List<Emprunt> getEmpruntsEnCours() {
    return empruntsEnCours;
}

public Membre(int id, String nom, String prenom) {
    this.id = id;
    this.nom = nom;
    this.prenom = prenom;
    this.soldeAmende = 0.0;
    this.empruntsEnCours = new ArrayList<>();
    this.dateInscription = new Date();
}
// getters et setters:

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Double getSoldeAmendes() {
        return soldeAmende;
    }

    public void setSoldeAmendes(Double soldeAmendes) {
        this.soldeAmende = soldeAmendes;
    }

    public Date getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(Date dateInscription) {
        this.dateInscription = dateInscription;
    }

}