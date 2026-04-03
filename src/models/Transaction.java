package models;

import enums.EnumTypeTransaction;
import java.time.LocalDate;

public class Transaction {
    private int id;
    private int caisseId;
    private Integer motifId;
    private double montant;
    private LocalDate date;
    private EnumTypeTransaction type;
    private String description;

    // Constructeurs
    // 1er cas: On créé une nouvelle transaction donc pas d'id
    public Transaction(int caisseId, Integer motifId, double montant, LocalDate date, EnumTypeTransaction type, String description){
        this.caisseId = caisseId;
        this.motifId = motifId;
        this.montant = montant;
        this.date = date;
        this.type = type;
        this.description = description;

    } 
    //2e cas : Lecture depuis la base  
    public Transaction(int id, int caisseId, Integer motifId, double montant, LocalDate date, EnumTypeTransaction type, String description){
        this.id = id;
        this.caisseId = caisseId;
        this.motifId = motifId;
        this.montant = montant;
        this.date = date;
        this.type = type;
        this.description = description;

    } 

    // Getters
    public int getId(){ return this.id; }

    public int getCaisseId(){ return this.caisseId; }
    
    public Integer getMotifId(){ return this.motifId; }

    public double getMontant(){ return this.montant; }

    public LocalDate getDate(){ return this.date; }

    public EnumTypeTransaction getType(){ return this.type; }

    public String getDescription(){ return this.description; }


    // Setters
    public void setId(int id){ this.id = id; }

    public void setCaisseId(int caisseId){ this.caisseId = caisseId; }

    public void setMotifId(Integer motifId){ this.motifId = motifId; }

    public void setMontant(double montant){ this.montant = montant; }

    public void setDate(LocalDate date){ this.date = date; }

    public void setType(EnumTypeTransaction type){ this.type = type; }

    public void setDescription(String description){ this.description = description; }


    // Méthodes
    @Override
    public String toString(){
        return """
                Transaction{
                    id = %s,
                    caisseId = %s,
                    motifId = %s,
                    montant = %s,
                    date = %s,
                    type = %s,
                    description = %s
                }
                """.formatted(  this.id,
                                this.caisseId, 
                                this.motifId != null ? this.motifId : "aucun",
                                this.montant,
                                this.date,
                                this.type,
                                this.description
                            );
    }

}
