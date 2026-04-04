import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;
import requetes.AmendeDB;
import requetes.CaisseDB;
public class Main {
    
    public static void main(String[] args){
        try {    
            Connection connection = DatabaseConnection.getInstance();

            // Afficher toutes les amendes non payées
            AmendeDB.afficherAmendes(AmendeDB.findAll());

            // Afficher le solde actuel de la caisse
            System.out.println("\n\nLe solde actuel de la caisse 1 : " + CaisseDB.getSolde(1));

            // Payer l'amende id  = 1, membre 2 et caisse 1
            // GestionAmendes.payerAmende(2, 5, 1);

            // Nouvel Etat
            AmendeDB.afficherAmendes(AmendeDB.findAll());
            // Afficher le solde actuel de la caisse
            System.out.println("\n\nLe solde actuel de la caisse 1 : " + CaisseDB.getSolde(1));

            // Historique des transactions
            CaisseDB.afficherHistorique();

        } 
        catch (SQLException e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
        }finally {
            DatabaseConnection.close();
        }
        
    }

}
