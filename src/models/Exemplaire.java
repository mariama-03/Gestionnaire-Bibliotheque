package models;
import enums.EnumEtatLivre;


public class Exemplaire {
    private int id;
    private EnumEtatLivre etat;
    private int idlivre;
    private int annexeid;

    public Exemplaire(int id, EnumEtatLivre etat, int idlivre, int annexeid){
        this.id = id;
        this.etat = etat;
        this.idlivre = idlivre;
        this.annexeid = annexeid;
    } 

    public Exemplaire(EnumEtatLivre etat, int idlivre, int annexeid) {
        this.etat     = etat;
        this.idlivre  = idlivre;
        this.annexeid = annexeid;
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public EnumEtatLivre getEtat(){
        return etat;
    }

    public int getIdLivre(){
        return idlivre;
    }

    public int getAnnexeid(){
        return annexeid;
    }

    public void setAnnexeid(int annexeid){
        this.annexeid = annexeid;
    }

    public boolean estDisponible() {
        return this.etat == EnumEtatLivre.DISPONIBLE;
    }

    public void setEtat(EnumEtatLivre nouveletat){
        this.etat = nouveletat;
    }

    public String toString() {
        return String.format("[Exemplaire #%d] livre_id=%d | annexe_id=%d | état=%s",
        id, idlivre, annexeid, etat);
    }
}
