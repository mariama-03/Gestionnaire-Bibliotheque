package requetes;
import config.DatabaseConnection;
import models.Livre;
import java.util.List;
import java.sql.*;
import java.util.ArrayList;
 
public class LivreDB {
 
    public static void save(Livre livre) throws SQLException {
 
        if (isbnExiste(livre.getIsbn())) {
            throw new SQLException("Erreur : ISBN deja existant -> " + livre.getIsbn());
        }
 
        // CORRECTION : anneePublication -> annee_publication (vrai nom de colonne SQL)
        String sql = "INSERT INTO Livre (isbn, titre, genre, annee_publication) VALUES (?, ?, ?, ?)";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        stmt.setString(1, livre.getIsbn());
        stmt.setString(2, livre.getTitre());
        stmt.setString(3, livre.getGenre());
        stmt.setInt(4, livre.getAnneePublication());
        stmt.executeUpdate();
 
        ResultSet Keys = stmt.getGeneratedKeys();
        if (Keys.next()) {
            int idgenere = Keys.getInt(1);
            livre.setId(idgenere);
        }
        stmt.close();
        System.out.println("Livre sauvegarde avec succes!");
    }
 
    public static boolean isbnExiste(String isbn) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Livre WHERE isbn = ?";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
        stmt.setString(1, isbn);
 
        ResultSet rs = stmt.executeQuery();
        int total = 0;
        if (rs.next()) {
            total = rs.getInt(1);
        }
 
        stmt.close();
        return total > 0;
    }
 
    public static Livre findById(int id) throws SQLException {
        String sql = "SELECT * FROM Livre WHERE id = ?";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
        stmt.setInt(1, id);
 
        ResultSet rs = stmt.executeQuery();
 
        if (rs.next()) {
            int idlu = rs.getInt("id");
            String isbnlu = rs.getString("isbn");
            String titrelu = rs.getString("titre");
            String genrelu = rs.getString("genre");
            int anneePublicationlu = rs.getInt("annee_publication");
            stmt.close();
            return new Livre(idlu, isbnlu, titrelu, genrelu, anneePublicationlu);
        }
        stmt.close();
        return null;
    }
 
    public static List<Livre> findByAuteur(int auteur_id) throws SQLException {
        // CORRECTION : ta table Livre n'a pas de colonne auteur_id
        // On passe par la table de liaison est_auteur
        String sql = "SELECT l.* FROM Livre l " +
                     "JOIN est_auteur ea ON l.id = ea.livre_id " +
                     "WHERE ea.auteur_id = ?";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
        stmt.setInt(1, auteur_id);
 
        ResultSet rs = stmt.executeQuery();
        List<Livre> liste = new ArrayList<>();
 
        while (rs.next()) {
            int id = rs.getInt("id");
            String isbn = rs.getString("isbn");
            String titre = rs.getString("titre");
            String genre = rs.getString("genre");
            int anneePublication = rs.getInt("annee_publication");
 
            liste.add(new Livre(id, isbn, titre, genre, anneePublication));
        }
 
        stmt.close();
        return liste;
    }
 
    public static List<Livre> findAll() throws SQLException {
        String sql = "SELECT * FROM Livre";
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        List<Livre> liste = new ArrayList<>();
 
        while (rs.next()) {
            int id = rs.getInt("id");
            String isbn = rs.getString("isbn");
            String titre = rs.getString("titre");
            String genre = rs.getString("genre");
            int anneePublication = rs.getInt("annee_publication");
 
            liste.add(new Livre(id, isbn, titre, genre, anneePublication));
        }
 
        stmt.close();
        return liste;
    }
 
    public static void update(Livre livre) throws SQLException {
        // CORRECTION : anneePublication -> annee_publication + suppression de auteur_id
        // (auteur_id n'est pas dans ta table Livre) + setInt(5) pour le WHERE
        String sql = "UPDATE Livre SET isbn = ?, titre = ?, genre = ?, annee_publication = ? WHERE id = ?";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
 
        stmt.setString(1, livre.getIsbn());
        stmt.setString(2, livre.getTitre());
        stmt.setString(3, livre.getGenre());
        stmt.setInt(4, livre.getAnneePublication());
        stmt.setInt(5, livre.getId());
 
        stmt.executeUpdate();
        stmt.close();
    }
 
    public static void delete(int id) throws SQLException {
        String sql = "DELETE FROM Livre WHERE id = ?";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
        stmt.setInt(1, id);
 
        stmt.executeUpdate();
        stmt.close();
        System.out.println("Livre supprime avec succes!");
    }
}