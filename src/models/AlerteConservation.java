package models;

import java.time.LocalDateTime;

public class AlerteConservation {

    private int           id;
    private int           capteurId;
    private double        valeurMesuree;
    private String        typeAlerte;
    private LocalDateTime horodatage;
    private boolean       traitee;

    // Constructeur pour la récupération depuis la BDD
    public AlerteConservation(int id, int capteurId, double valeurMesuree,
                               String typeAlerte, LocalDateTime horodatage, boolean traitee) {
        this.id           = id;
        this.capteurId    = capteurId;
        this.valeurMesuree = valeurMesuree;
        this.typeAlerte   = typeAlerte;
        this.horodatage   = horodatage;
        this.traitee      = traitee;
    }

    // Constructeur pour une nouvelle alerte (horodatage = maintenant, traitee = false)
    public AlerteConservation(int capteurId, double valeurMesuree, String typeAlerte) {
        this.capteurId    = capteurId;
        this.valeurMesuree = valeurMesuree;
        this.typeAlerte   = typeAlerte;
        this.horodatage   = LocalDateTime.now();
        this.traitee      = false;
    }

    // Marque l'alerte comme traitée
    public void traiter() {
        this.traitee = true;
    }

    // Getters
    public int           getId()           { return id; }
    public int           getCapteurId()    { return capteurId; }
    public double        getValeurMesuree(){ return valeurMesuree; }
    public String        getTypeAlerte()   { return typeAlerte; }
    public LocalDateTime getHorodatage()   { return horodatage; }
    public boolean       isTraitee()       { return traitee; }

    // Setters
    public void setId(int id)               { this.id = id; }
    public void setTraitee(boolean traitee) { this.traitee = traitee; }

    @Override
    public String toString() {
        return String.format("[%s] %s | Capteur #%d | Valeur: %.1f | Traitee: %s",
            horodatage.toLocalDate(), typeAlerte, capteurId, valeurMesuree, traitee ? "Oui" : "Non");
    }
}
