package models;

public class CapteurEnvironnement {

    private int    id;
    private int    annexeId;
    private String type;           // "TEMPERATURE" ou "HUMIDITE"
    private double valeurActuelle;
    private double seuilMin;
    private double seuilMax;

    public CapteurEnvironnement(int id, int annexeId, String type,
                                double valeurActuelle, double seuilMin, double seuilMax) {
        this.id            = id;
        this.annexeId      = annexeId;
        this.type          = type;
        this.valeurActuelle = valeurActuelle;
        this.seuilMin      = seuilMin;
        this.seuilMax      = seuilMax;
    }

    // Met à jour la valeur mesurée (simulation d'une mesure)
    public void mesurer(double nouvelleValeur) {
        this.valeurActuelle = nouvelleValeur;
    }

    // Retourne true si la valeur dépasse les seuils
    public boolean estHorsLimite() {
        return valeurActuelle < seuilMin || valeurActuelle > seuilMax;
    }

    // Retourne le type d'alerte correspondant
    public String getTypeAlerte() {
        if (!estHorsLimite()) return null;
        if (type.equalsIgnoreCase("TEMPERATURE")) {
            return valeurActuelle > seuilMax ? "TEMPERATURE_ELEVEE" : "TEMPERATURE_BASSE";
        }
        if (type.equalsIgnoreCase("HUMIDITE")) {
            return valeurActuelle > seuilMax ? "HUMIDITE_ELEVEE" : "HUMIDITE_BASSE";
        }
        return "ALERTE_" + type.toUpperCase();
    }

    // Getters
    public int    getId()             { return id; }
    public int    getAnnexeId()       { return annexeId; }
    public String getType()           { return type; }
    public double getValeurActuelle() { return valeurActuelle; }
    public double getSeuilMin()       { return seuilMin; }
    public double getSeuilMax()       { return seuilMax; }

    // Setter
    public void setValeurActuelle(double valeurActuelle) {
        this.valeurActuelle = valeurActuelle;
    }

    @Override
    public String toString() {
        return String.format("Capteur[id=%d, type=%s, annexe=%d, valeur=%.1f, seuils=[%.1f - %.1f]]",
                id, type, annexeId, valeurActuelle, seuilMin, seuilMax);
    }
}
