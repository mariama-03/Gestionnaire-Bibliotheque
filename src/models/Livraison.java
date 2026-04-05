package models;

import enums.EnumStatutLivraison;
import java.time.LocalDate;

public class Livraison {

    private int id;
    private int vehiculeId;
    private int annexeDepartId;
    private int annexeArriveeId;
    private LocalDate dateDepart;
    private LocalDate dateArrivee;
    private EnumStatutLivraison statut;

    // Constructeur pour une NOUVELLE livraison (pas encore en base)
    public Livraison(int vehiculeId, int annexeDepartId, int annexeArriveeId, LocalDate dateDepart) {
        this.vehiculeId      = vehiculeId;
        this.annexeDepartId  = annexeDepartId;
        this.annexeArriveeId = annexeArriveeId;
        this.dateDepart      = dateDepart;
        this.statut          = EnumStatutLivraison.EN_COURS;
    }

    // Constructeur pour lecture depuis la base (avec id)
    public Livraison(int id, int vehiculeId, int annexeDepartId, int annexeArriveeId, LocalDate dateDepart, EnumStatutLivraison statut) {
        this.id              = id;
        this.vehiculeId      = vehiculeId;
        this.annexeDepartId  = annexeDepartId;
        this.annexeArriveeId = annexeArriveeId;
        this.dateDepart      = dateDepart;
        this.statut          = statut;
    }

    // Getters
    public int getId()                      { return id; }
    public void setId(int id)               { this.id = id; }
    public int getVehiculeId()              { return vehiculeId; }
    public int getAnnexeDepartId()          { return annexeDepartId; }
    public int getAnnexeArriveeId()         { return annexeArriveeId; }
    public LocalDate getDateDepart()        { return dateDepart; }
    public LocalDate getDateArrivee()       { return dateArrivee; }
    public void setDateArrivee(LocalDate d) { this.dateArrivee = d; }
    public EnumStatutLivraison getStatut()  { return statut; }
    public void setStatut(EnumStatutLivraison statut) { this.statut = statut; }

    // Méthodes
    public void demarrer() {
        this.dateDepart = LocalDate.now();
        this.statut     = EnumStatutLivraison.EN_COURS;
    }

    public void finaliser() {
        this.statut     = EnumStatutLivraison.TERMINEE;
        this.dateArrivee = LocalDate.now();
    }

    public boolean estEnRetard() {
        return dateArrivee != null
            && LocalDate.now().isAfter(dateArrivee)
            && statut != EnumStatutLivraison.TERMINEE;
    }

    @Override
    public String toString() {
        return "Livraison [id=" + id
            + ", vehiculeId=" + vehiculeId
            + ", annexeDepartId=" + annexeDepartId
            + ", annexeArriveeId=" + annexeArriveeId
            + ", dateDepart=" + dateDepart
            + ", dateArrivee=" + dateArrivee
            + ", statut=" + statut + "]";
    }
}