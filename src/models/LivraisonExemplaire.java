package models;

import enums.EnumEtatReception;

public class LivraisonExemplaire {

    private int livraisonId;
    private int exemplaireId;
    private EnumEtatReception etatReception;

    // Constructeur pour un nouvel ajout (etat null = en transit)
    public LivraisonExemplaire(int livraisonId, int exemplaireId) {
        this.livraisonId  = livraisonId;
        this.exemplaireId = exemplaireId;
        this.etatReception = null;
    }

    // Constructeur pour lecture depuis la base
    public LivraisonExemplaire(int livraisonId, int exemplaireId, EnumEtatReception etatReception) {
        this.livraisonId   = livraisonId;
        this.exemplaireId  = exemplaireId;
        this.etatReception = etatReception;
    }

    public int getLivraisonId()               { return livraisonId; }
    public int getExemplaireId()              { return exemplaireId; }
    public EnumEtatReception getEtatReception() { return etatReception; }
    public void setEtatReception(EnumEtatReception e) { this.etatReception = e; }

    public void marquerRecu()       { this.etatReception = EnumEtatReception.BON_ETAT; }
    public void marquerEndommage()  { this.etatReception = EnumEtatReception.ENDOMMAGE; }

    @Override
    public String toString() {
        return "LivraisonExemplaire [livraisonId=" + livraisonId
            + ", exemplaireId=" + exemplaireId
            + ", etatReception=" + etatReception + "]";
    }
}