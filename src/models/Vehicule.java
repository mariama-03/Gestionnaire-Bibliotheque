
package models;
import enums.EnumEtatVoiture;
public class Vehicule {

    // Les attributs
    private int id;
    private String immatriculation;
    private int capacite;
    private EnumEtatVoiture etat;

    // Constructeur
    public Vehicule(int id, String immatriculation, int capacite) {
        this.id = id;
        this.immatriculation = immatriculation;
        this.capacite = capacite;
        this.etat = EnumEtatVoiture.DISPONIBLE;
    }

    // Getters
    public int getId() { return id; }
    public String getImmatriculation() { return immatriculation; }
    public int getCapacite() { return capacite; }
    public EnumEtatVoiture getEtat() { return etat; }

    // Méthodes demandées
    public boolean estDisponible() {
        return etat == EnumEtatVoiture.DISPONIBLE;
    }

    public void depart() {
        this.etat = EnumEtatVoiture.INDISPONIBLE;
    }

    public void arrivee() {
        this.etat = EnumEtatVoiture.DISPONIBLE;
    }

    @Override
    public String toString() {
        return "Vehicule [id=" + id + ", immatriculation=" + immatriculation + ", etat=" + etat + ",  capacite = " + capacite + "]";
    }
}