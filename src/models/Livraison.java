package models;

import enums.EnumStatutLivraison;
import java.time.LocalDate;

public class Livraison {

    private int id;
    private int vehiculeId;
    private int annexeDepartId;
    private int annexeArriveeId;
    private LocalDate dateDepart;
    private LocalDate dateRetourPrevue;
    private EnumStatutLivraison statut;

    // Constructeur
    public Livraison(int id, int vehiculeId, int annexeDepartId, int annexeArriveeId, LocalDate dateRetourPrevue) {
        this.id = id;
        this.vehiculeId = vehiculeId;
        this.annexeDepartId = annexeDepartId;
        this.annexeArriveeId = annexeArriveeId;
        this.dateRetourPrevue = dateRetourPrevue;
        this.statut = EnumStatutLivraison.EN_COURS;
    }

    // Getters
    public int getId() { return id; }
    public int getVehiculeId() { return vehiculeId; }
    public int getAnnexeDepartId() { return annexeDepartId; }
    public int getAnnexeArriveeId() { return annexeArriveeId; }
    public LocalDate getDateDepart() { return dateDepart; }
    public LocalDate getDateRetourPrevue() { return dateRetourPrevue; }
    public EnumStatutLivraison getStatut() { return statut; }

    // Méthodes
    public void demarrer() {
        this.dateDepart = LocalDate.now();
        this.statut = EnumStatutLivraison.EN_COURS;
    }

    public void finaliser() {
        this.statut = EnumStatutLivraison.TERMINEE;
    }

    public boolean estEnRetard() {
        return LocalDate.now().isAfter(dateRetourPrevue)
               && statut != EnumStatutLivraison.TERMINEE;
    }

    @Override
    public String toString() {
        return "Livraison [id=" + id
                + ", vehiculeId=" + vehiculeId
                + ", annexeDepartId=" + annexeDepartId
                + ", annexeArriveeId=" + annexeArriveeId
                + ", statut=" + statut + "]";
    }
}