package models;

import enums.EnumEtatReception;

public class LivraisonExemplaire {

    private int id;
    private int livraisonId;
    private int exemplaireId;
    private EnumEtatReception etatReception;

    // Constructeur
    public LivraisonExemplaire(int id, int livraisonId, int exemplaireId) {
        this.id = id;
        this.livraisonId = livraisonId;
        this.exemplaireId = exemplaireId;
        this.etatReception = EnumEtatReception.BON_ETAT;
    }

    // Getters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getLivraisonId() { return livraisonId; }
    public int getExemplaireId() { return exemplaireId; }
    public EnumEtatReception getEtatReception() { return etatReception; }

    // Méthodes
    public void marquerRecu() {
        this.etatReception = EnumEtatReception.BON_ETAT;
    }

    public void marquerEndommage() {
        this.etatReception = EnumEtatReception.ENDOMMAGE;
    }

    @Override
    public String toString() {
        return "LivraisonExemplaire [id=" + id
                + ", livraisonId=" + livraisonId
                + ", exemplaireId=" + exemplaireId
                + ", etatReception=" + etatReception + "]";
    }
}