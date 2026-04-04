package requetes;

import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import models.Membre;


public class MembreDB {
        public static void save(Membre membre)throws SQLException {
            // Code pour ajouter un membre à la base de données
            Connection conn = DatabaseConnection.getInstance();
            String sql = "INSERT INTO membre (prenom, nom, solde_amendes, date_inscription) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, membre.getPrenom());
            stmt.setString(2, membre.getNom());  
            stmt.setDouble(3, membre.getSoldeAmendes());
            stmt.setDate(4, new java.sql.Date(membre.getDateInscription().getTime()));
            stmt.executeUpdate();

            ResultSet Keys = stmt.getGeneratedKeys();
            if (Keys.next()) {
                int idGenere = Keys.getInt(1);
                membre.setId(idGenere);
            }

            stmt.close();
            System.out.println("Membre ajoute avec succès!");
        }

    public static Membre findById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getInstance();
        String sql = "SELECT * FROM membre WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rslt = stmt.executeQuery();
        
        if (rslt.next()) {
            Membre membre = new Membre(
                rslt.getInt("id"),
                rslt.getString("nom"),
                rslt.getString("prenom")
            );
            membre.setSoldeAmendes(rslt.getDouble("solde_amendes"));
            membre.setDateInscription(rslt.getDate("date_inscription"));
            return membre;
        }
        rslt.close();
        stmt.close();
        return null;
    }

        public static List<Membre> findAll () throws SQLException {
            Connection conn = DatabaseConnection.getInstance();
            String sql = "SELECT * FROM membre";
            PreparedStatement stmt = conn.prepareStatement(sql);   
            ResultSet rslt = stmt.executeQuery();
            List<Membre> membres = new ArrayList<>();
            while (rslt.next()) {
                Membre membre = new Membre(
                    rslt.getInt("id"),
                    rslt.getString("nom"),
                    rslt.getString("prenom")
                );
                membre.setSoldeAmendes(rslt.getDouble("solde_amendes"));
                membres.add(membre);
            }
            rslt.close();
            stmt.close();
            return membres;
        }
    // methode update
    public static void update(Membre membre) throws SQLException {
        Connection conn = DatabaseConnection.getInstance();
        String sql = "UPDATE membre SET prenom = ?, nom = ?, solde_amendes = ? WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, membre.getPrenom());
        stmt.setString(2, membre.getNom());
        stmt.setDouble(3, membre.getSoldeAmendes());
        stmt.setInt(4, membre.getId());
        stmt.executeUpdate();

        stmt.close();
        System.out.println("Membre mis à jour avec succès!");
    }
    // methode updateSoldeAmendes
    public static void updateSoldeAmendes(int membreId, Double nouveauSolde) throws SQLException {
        Connection conn = DatabaseConnection.getInstance();
        String sql = "UPDATE membre SET solde_amendes = ? WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setDouble(1, nouveauSolde);
        stmt.setInt(2, membreId);
        stmt.executeUpdate();

        stmt.close();
        System.out.println("Solde des amendes mis à jour avec succès!");
    }

    
}
