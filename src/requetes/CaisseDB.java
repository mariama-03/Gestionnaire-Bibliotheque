package requetes;

import config.DatabaseConnection;
import models.Caisse;
import java.sql.*;

public class CaisseDB {

    
    public static Caisse getCaisse(int id) throws SQLException {
        String sql = "SELECT * FROM caisse WHERE id = ?";

        Connection connexion = DatabaseConnection.getInstance();
        PreparedStatement stmt = connexion.prepareStatement(sql);
        stmt.setInt(1, id);

        ResultSet res = stmt.executeQuery();
        Caisse caisse = null;

        if (res.next()) {
            caisse = new Caisse(
                res.getInt("id"),
                res.getDouble("solde")
            );
        }

        res.close();
        stmt.close();
        return caisse;
    }

    
    public static void updateSolde(Caisse caisse) throws SQLException {
        String sql = "UPDATE caisse SET solde = ? WHERE id = ?";

        Connection connexion = DatabaseConnection.getInstance();
        PreparedStatement stmt = connexion.prepareStatement(sql);

        stmt.setDouble(1, caisse.getSolde());
        stmt.setInt(2, caisse.getId());

        stmt.executeUpdate();
        
        stmt.close();
    }

   
    public static double getSolde(int id) throws SQLException {
        String sql = "SELECT solde FROM caisse WHERE id = ?";

        Connection connexion = DatabaseConnection.getInstance();
        PreparedStatement stmt = connexion.prepareStatement(sql);
        stmt.setInt(1, id);

        ResultSet res = stmt.executeQuery();
        double solde = 0.0;

        if (res.next()) {
            solde = res.getDouble("solde");
        }

        res.close();
        stmt.close();
        return solde;
    }

    
    public static void afficherHistorique() throws SQLException {
        TransactionDB.afficherHistorique();
    }
}