package requetes;
import config.DatabaseConnection;
import models.Auteur;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;
 
public class AuteurDB {
 
    public static void save(Auteur auteur) throws SQLException {
        // CORRECTION : parenthese fermante ajoutee apres biographie
        String sql = "INSERT INTO Auteur (nom, prenom, nationalite, biographie) VALUES (?, ?, ?, ?)";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
 
        stmt.setString(1, auteur.getNom());
        stmt.setString(2, auteur.getPrenom());
        stmt.setString(3, auteur.getNationalite());
        stmt.setString(4, auteur.getBiographie());
        stmt.executeUpdate();
 
        ResultSet Keys = stmt.getGeneratedKeys();
        if (Keys.next()) {
            int idgenere = Keys.getInt(1);
            auteur.setId(idgenere);
        }
 
        stmt.close();
        System.out.println("Auteur enregistre avec succes!");
    }
 
    public static Auteur findById(int id) throws SQLException {
        String sql = "SELECT * FROM Auteur WHERE id = ?";
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
 
        stmt.setInt(1, id);
 
        ResultSet rs = stmt.executeQuery();
 
        if (rs.next()) {
            int idauteur = rs.getInt("id");
            String nomauteur = rs.getString("nom");
            String prenomauteur = rs.getString("prenom");
            String nationaliteauteur = rs.getString("nationalite");
            String biographieauteur = rs.getString("biographie");
 
            stmt.close();
            return new Auteur(idauteur, nomauteur, prenomauteur, nationaliteauteur, biographieauteur);
        }
        stmt.close();
        return null;
    }
 
    public static List<Auteur> findAll() throws SQLException {
        String sql = "SELECT * FROM Auteur ORDER BY nom";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
 
        ResultSet rs = stmt.executeQuery();
 
        List<Auteur> liste = new ArrayList<>();
 
        while (rs.next()) {
            int idauteur = rs.getInt("id");
            String nomauteur = rs.getString("nom");
            String prenomauteur = rs.getString("prenom");
            String nationaliteauteur = rs.getString("nationalite");
            String biographieauteur = rs.getString("biographie");
 
            liste.add(new Auteur(idauteur, nomauteur, prenomauteur, nationaliteauteur, biographieauteur));
        }
 
        stmt.close();
        return liste;
    }
 
    public static void update(Auteur auteur) throws SQLException {
        // CORRECTION 1 : virgule en trop supprimee a la fin du SQL
        // CORRECTION 2 : executeUpdate() au lieu de executeQuery()
        String sql = "UPDATE Auteur SET nom = ?, prenom = ?, nationalite = ?, biographie = ? WHERE id = ?";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
 
        stmt.setString(1, auteur.getNom());
        stmt.setString(2, auteur.getPrenom());
        stmt.setString(3, auteur.getNationalite());
        stmt.setString(4, auteur.getBiographie());
        stmt.setInt(5, auteur.getId());
 
        stmt.executeUpdate();
        stmt.close();
 
        System.out.println("Auteur mis a jour avec succes!");
    }
 
    public static void delete(int id) throws SQLException {
        String sql = "DELETE FROM Auteur WHERE id = ?";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
        stmt.setInt(1, id);
 
        stmt.executeUpdate();
        stmt.close();
 
        System.out.println("Auteur supprime avec succes!");
    }
}
 