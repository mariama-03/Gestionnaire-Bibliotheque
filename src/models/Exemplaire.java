package models;
import enums.EnumEtatlivre;


public class Exemplaire {
    private int id;
    private EnumEtatlivre etat;
    private int idlivre;
    private int annexeid;

    public Exemplaire(int id, EnumEtatlivre etat, int idlivre, int annexeid){
        this.id = id;
        this.etat = etat;
        this.idlivre = idlivre;
        this.annexeid = annexeid;
    } 

    public Exemplaire(EnumEtatlivre etat, int idlivre, int annexeid) {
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
    public EnumEtatlivre getEtat(){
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
        return this.etat == EnumEtatlivre.DISPONIBLE;
    }

    public void setEtat(EnumEtatlivre nouveletat){
        this.etat = nouveletat;
    }

    public String toString() {
        return String.format("[Exemplaire #%d] livre_id=%d | annexe_id=%d | état=%s",
        id, idlivre, annexeid, etat);
    }
}
