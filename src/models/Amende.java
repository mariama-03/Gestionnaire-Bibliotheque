package models;

import enums.EnumStatutAmende;
import java.time.LocalDate;

public class Amende {
    private int id;
    private int empruntId;
    private LocalDate dateEmission;
    private double montant;
    private EnumStatutAmende statut;

    // Constructeurs
    // 1er cas : On crée une nouvelle amende (elle n'existe pas encore en base)
    public Amende(int empruntId, LocalDate dateEmission, double montant){
        this.empruntId = empruntId;
        this.dateEmission = dateEmission;
        this.montant = montant;
        this.statut = EnumStatutAmende.NON_PAYEE; // Le statut est automatiquement non payé
    }


    // 2e cas : On récupere une amende depuis la base de données. Dans ce cas, tous les paramètres sont nécessaires
    public Amende(int id, int empruntId, LocalDate dateEmission, double montant, EnumStatutAmende statut){
        this.id = id;
        this.empruntId = empruntId;
        this.dateEmission = dateEmission;
        this.montant = montant;
        this.statut = statut;
    }

    // Getters
    public int getId(){ return this.id; }

    public int getEmpruntId(){ return this.empruntId; }

    public LocalDate getDateEmission(){ return this.dateEmission; }

    public double getMontant(){ return this.montant; }

    public EnumStatutAmende getStatut(){ return this.statut; }

    // Setters
    public void setId(int id){ this.id = id; }

    public void setEmpruntId(int empruntId){ this.empruntId = empruntId; }

    public void setDateEmission(LocalDate dateEmission){ this.dateEmission = dateEmission; }

    public void setMontant(double montant){ this.montant = montant; }

    public void setStatut(EnumStatutAmende statut){ this.statut = statut; }


    //Tarif journalier de l'amende
    public static final double TARIF_JOURNALIER = 500.0;
    

    // Méthodes
    public boolean estPayee(){
        return this.statut == EnumStatutAmende.PAYEE;
    }
    
    public void payer(){
        this.statut = EnumStatutAmende.PAYEE;
    }

    public static double calculerMontant(int nombreJoursRetard){
        return nombreJoursRetard * TARIF_JOURNALIER;
    }

    @Override
    public String toString(){
        return """
                Amende{
                    id = %s,
                    empruntId = %s,
                    dateEmission = %s,
                    montant = %s FCFA,
                    statut= %s
                }
       """.formatted(this.id, this.empruntId, this.dateEmission, this.montant, this.statut);
    }
}
