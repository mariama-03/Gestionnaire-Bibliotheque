package models;

public class Caisse {
    private int id;
    private double solde;


    // Constructeur
    public Caisse(int id, double solde){
        this.id = id;
        this.solde = solde;
    }

    // Getters
    public int getId(){ return this.id; }

    public double getSolde(){ return this.solde; }

    // Setters
    public void setId(int id){ this.id = id; }

    public void setSolde(double solde){ this.solde = solde; }


    // Méthodes
    public void encaisser(double montant){
        if(montant <= 0){
            throw new IllegalArgumentException("Le montant reçu doit être positif. Reçu: " + montant);
        }
        this.solde += montant;
    }

    @Override
    public String toString(){
        return """
                Caisse{
                    id = %s,
                    solde = %s 
                }
                """.formatted(this.id, this.solde);
    }
}
