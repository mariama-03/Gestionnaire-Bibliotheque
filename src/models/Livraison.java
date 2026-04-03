package models;

import enums.EnumStatutLivraison;
import java.time.LocalDate;

public class Livraison {

    private int id;
    private Vehicule vehicule;
    private Annexe annexeDepart;
    private Annexe annexeArrivee;
    private LocalDate dateDepart;
    private LocalDate dateRetourPrevue;
    private EnumStatutLivraison statut;

    // Constructeur
    public Livraison(int id, Vehicule vehicule, Annexe annexeDepart, Annexe annexeArrivee, LocalDate dateRetourPrevue) {
        this.id = id;
        this.vehicule = vehicule;
        this.annexeDepart = annexeDepart;
        this.annexeArrivee = annexeArrivee;
        this.dateRetourPrevue = dateRetourPrevue;
        this.statut = EnumStatutLivraison.BON_ETAT;
    }

    // Getters
    public int getId() { return id; }
    public Vehicule getVehicule() { return vehicule; }
    public Annexe getAnnexeDepart() { return annexeDepart; }
    public Annexe getAnnexeArrivee() { return annexeArrivee; }
    public LocalDate getDateDepart() { return dateDepart; }
    public LocalDate getDateRetourPrevue() { return dateRetourPrevue; }
    public EnumStatutLivraison getStatut() { return statut; }

    // Méthodes demandées
    public void demarrer() {
        this.dateDepart = LocalDate.now();
        this.vehicule.depart();
    }

    public void finaliser() {
        this.statut = EnumStatutLivraison.TERMINEE;
        this.vehicule.arrivee();
    }

    public boolean estEnRetard() {
        return LocalDate.now().isAfter(dateRetourPrevue) 
               && statut != EnumStatutLivraison.TERMINEE;
    }

    @Override
    public String toString() {
        return "Livraison [id=" + id 
                + ", vehicule=" + vehicule.getImmatriculation()
                + ", depart=" + annexeDepart.getNom()
                + ", arrivee=" + annexeArrivee.getNom()
                + ", statut=" + statut + "]";
    }
}