package models;
import enums.EnumStatutEmprunt;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprunt {
    private int id;
    private int membreId;
    private int exemplaireId;
    private LocalDate DateEmprunt;
    private LocalDate DateRetourPrevue;
    private LocalDate DateRetourEffective;
    private EnumStatutEmprunt statut;

    private final int NOMBRE_JOURS_EMPRUNT = 15;

    public Emprunt(int id, int membreId, int exemplaireId) {
        this.id = id;
        this.membreId = membreId;
        this.exemplaireId = exemplaireId;
        this.DateEmprunt = LocalDate.now();
        this.DateRetourPrevue = DateEmprunt.plusDays(NOMBRE_JOURS_EMPRUNT);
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

    public LocalDate getDateEmprunt() {
        return DateEmprunt;
    }

    public void setDateEmprunt(LocalDate DateEmprunt) {
        this.DateEmprunt = DateEmprunt;
    }

    public LocalDate getDateRetourPrevue() {
        return DateRetourPrevue;
    }

    public void setDateRetourPrevue(LocalDate DateRetourPrevue) {
        this.DateRetourPrevue = DateRetourPrevue;
    }

    public LocalDate getDateRetourEffective() {
        return DateRetourEffective;
    }

    public void setDateRetourEffective(LocalDate DateRetourEffective) {
        this.DateRetourEffective = DateRetourEffective;
    }

    public EnumStatutEmprunt getStatut() {
        return statut;
    }

    public void setStatut(EnumStatutEmprunt statut) {
        this.statut = statut;
    }
    
    public boolean estEnRetard() {
        if (statut == EnumStatutEmprunt.EN_COURS) {
            LocalDate aujourdHui = LocalDate.now();
            return aujourdHui.isAfter(DateRetourPrevue);
        }
        return false;
    }   

    public int calculerJoursRetard() {
        if (estEnRetard()) {
            LocalDate aujourdHui = LocalDate.now();
            long temps = ChronoUnit.DAYS.between(DateRetourPrevue, aujourdHui);
            return (int) temps;
        }
        return 0;
    }

    public void retour(LocalDate DateRetour) {
        this.DateRetourEffective = DateRetour;
        this.statut = EnumStatutEmprunt.TERMINE;
    }

    @Override
    public String toString(){
        return """
                Emprunt{
                    id = %s,
                    membreId = %s,
                    exemplaireId = %s,
                    dateEmprunt = %s,
                    dateRetourPrevue = %s,
                    dateRetourEffective = %s,
                    statut = %s
                }
       """.formatted(this.id, this.membreId, this.exemplaireId, this.DateEmprunt, this.DateRetourPrevue, this.DateRetourEffective, this.statut);
    }

}


