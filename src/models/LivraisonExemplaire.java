package models;

import enums.EnumEtatReception;

public class LivraisonExemplaire {

    private int id;
    private Livraison livraison;
    private int exemplaireId;
    private EnumEtatReception etatReception;
    private boolean recu;

    // Constructeur
    public LivraisonExemplaire(int id, Livraison livraison, int exemplaireId) {
        this.id = id;
        this.livraison = livraison;
        this.exemplaireId = exemplaireId;
        this.recu = false;
        this.etatReception = EnumEtatReception.BON_ETAT;
    }

    // Getters
    public int getId() { return id; }
    public Livraison getLivraison() { return livraison; }
    public int getExemplaireId() { return exemplaireId; }
    public EnumEtatReception getEtatReception() { return etatReception; }
    public boolean isRecu() { return recu; }

    // Méthodes demandées
    public void marquerRecu() {
        this.recu = true;
    }

    public void marquerEndommage() {
        this.etatReception = EnumEtatReception.ENDOMMAGE;
    }

    @Override
    public String toString() {
        return "LivraisonExemplaire [id=" + id 
                + ", exemplaireId=" + exemplaireId
                + ", recu=" + recu
                + ", etat=" + etatReception + "]";
    }
}