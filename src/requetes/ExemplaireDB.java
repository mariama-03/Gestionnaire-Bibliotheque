package requetes;
import config.DatabaseConnection;
import enums.EnumEtatLivre;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import models.Exemplaire;
 
public class ExemplaireDB {
 
    public static void save(Exemplaire exemplaire) throws SQLException {
        String sql = "INSERT INTO Exemplaire (etat, livre_id, annexe_id) VALUES (?::enum_etat_livre, ?, ?)";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
 
        stmt.setString(1, exemplaire.getEtat().name());
        stmt.setInt(2, exemplaire.getIdLivre());
        stmt.setInt(3, exemplaire.getAnnexeid());
 
        stmt.executeUpdate();
 
        ResultSet Keys = stmt.getGeneratedKeys();
        if (Keys.next()) {
            int idgenere = Keys.getInt(1);
            exemplaire.setId(idgenere);
        }
 
        stmt.close();
        System.out.println("Exemplaire enregistre avec succes!");
    }
 
    public static List<Exemplaire> findByLivre(int id_livre) throws SQLException {
        String sql = "SELECT * FROM Exemplaire WHERE livre_id = ?";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
        stmt.setInt(1, id_livre);
 
        ResultSet rs = stmt.executeQuery();
 
        List<Exemplaire> liste = new ArrayList<>();
 
        while (rs.next()) {
            int idex = rs.getInt("id");
            EnumEtatLivre etatex = EnumEtatLivre.valueOf(rs.getString("etat"));
            int annexeidex = rs.getInt("annexe_id");
            int idlivreex = rs.getInt("livre_id");
 
            liste.add(new Exemplaire(idex, etatex, idlivreex, annexeidex));
        }
        return liste;
    }
 
    public static List<Exemplaire> findDisponible(int id_Livre) throws SQLException {
        String sql = "SELECT * FROM Exemplaire WHERE livre_id = ? AND etat = 'DISPONIBLE'";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
        stmt.setInt(1, id_Livre);
 
        ResultSet rs = stmt.executeQuery();
 
        List<Exemplaire> liste = new ArrayList<>();
 
        while (rs.next()) {
            int idex = rs.getInt("id");
            EnumEtatLivre etatex = EnumEtatLivre.valueOf(rs.getString("etat"));
            int annexeidex = rs.getInt("annexe_id");
            int idLivreex = rs.getInt("livre_id");
 
            liste.add(new Exemplaire(idex, etatex, idLivreex, annexeidex));
        }
        return liste;
    }
 
    public static int countByLivre(int id_livre) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Exemplaire WHERE livre_id = ?";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
        stmt.setInt(1, id_livre);
 
        ResultSet rs = stmt.executeQuery();
        int total = 0;
        if (rs.next()) {
            total = rs.getInt(1);
        }
 
        stmt.close();
        return total;
    }
 
    public static void setEtat(int id_exemplaire, EnumEtatLivre nouvel_etat) throws SQLException {
        String sql = "UPDATE Exemplaire SET etat = ?::enum_etat_livre WHERE id = ?";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
 
        stmt.setString(1, nouvel_etat.name());
        stmt.setInt(2, id_exemplaire);
        stmt.executeUpdate();
        stmt.close();
 
        System.out.println("Etat de l'exemplaire mis a jour avec succes!");
    }
 
    public static void updateAnnexe(int id_exemplaire, int annexe_id) throws SQLException {
        String sql = "UPDATE Exemplaire SET annexe_id = ? WHERE id = ?";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
 
        stmt.setInt(1, annexe_id);
        stmt.setInt(2, id_exemplaire);
 
        stmt.executeUpdate();
        stmt.close();

        System.out.println("Annexe mis à jour avec succès!");
    }
}