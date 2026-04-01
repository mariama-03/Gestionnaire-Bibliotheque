package models;
import java.util.Date;
import enums.EnumStatutEmprunt;


public class Emprunt {
    private int id;
    private int membreId;
    private int exemplaireId;
    private Date dateEmprunt;
    private Date dateRetourPrevue;
    private Date dateRetourEffective;
    private EnumStatutEmprunt statut;

    public Emprunt(int id, int membreId, int exemplaireId, Date dateEmprunt, Date dateRetourPrevue) {
        this.id = id;
        this.membreId = membreId;
        this.exemplaireId = exemplaireId;
        this.dateEmprunt = dateEmprunt;
        this.dateRetourPrevue = dateRetourPrevue;
        this.statut = EnumStatutEmprunt.EN_COURS;
    }

    // getters et setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMembreId() {
        return membreId;
    }

    public void setMembreId(int membreId) {
        this.membreId = membreId;
    }

    public int getExemplaireId() {
        return exemplaireId;
    }

    public void setExemplaireId(int exemplaireId) {
        this.exemplaireId = exemplaireId;
    }

    public Date getDateEmprunt() {
        return dateEmprunt;
    }

    public void setDateEmprunt(Date dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public Date getDateRetourPrevue() {
        return dateRetourPrevue;
    }

    public void setDateRetourPrevue(Date dateRetourPrevue) {
        this.dateRetourPrevue = dateRetourPrevue;
    }

    public Date getDateRetourEffective() {
        return dateRetourEffective;
    }

    public void setDateRetourEffective(Date dateRetourEffective) {
        this.dateRetourEffective = dateRetourEffective;
    }

    public EnumStatutEmprunt getStatut() {
        return statut;
    }

    public void setStatut(EnumStatutEmprunt statut) {
        this.statut = statut;
    }
    
    public boolean estEnRetard() {
        if (statut == EnumStatutEmprunt.EN_COURS) {
            Date aujourdHui = new Date();
            return aujourdHui.after(dateRetourPrevue);
        }
        return false;
    }   

    public int calculerJoursRetard() {
        if (estEnRetard()) {
            Date aujourdHui = new Date();
            long temps = aujourdHui.getTime() - dateRetourPrevue.getTime();
            return (int) (temps / (1000 * 60 * 60 * 24)); // Convertir en jours
        }
        return 0;
    }

    public void retour(Date dateRetour) {
        this.dateRetourEffective = dateRetour;
        this.statut = EnumStatutEmprunt.TERMINE;
    }

    @Override
    public String toString() {
        return super.toString();
    }

}


