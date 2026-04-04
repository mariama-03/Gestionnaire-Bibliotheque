package requetes;

import config.DatabaseConnection;
import enums.EnumStatutEmprunt;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import models.Emprunt;

public class EmpruntDB {

    public static void save(Emprunt emprunt) throws SQLException {

        if(!MembreDB.findById(emprunt.getMembreId()).peutEmprunter()){
            throw new SQLException("Emprunt non autorisé pour ce membre. SoldeAmende --> " + MembreDB.findById(emprunt.getMembreId()).getSoldeAmendes());
        }

        Connection conn = DatabaseConnection.getInstance();
        String sql = "INSERT INTO emprunt (membre_id, exemplaire_id, date_emprunt, date_retour_prevue, statut) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        stmt.setInt(1, emprunt.getMembreId());
        stmt.setInt(2, emprunt.getExemplaireId());
        stmt.setDate(3, Date.valueOf(emprunt.getDateEmprunt()));
        stmt.setDate(4, Date.valueOf(emprunt.getDateRetourPrevue()));
        stmt.setObject(5, emprunt.getStatut().name(), java.sql.Types.OTHER);
        //stmt.setString(5, emprunt.getStatut().name());
        stmt.executeUpdate();

        ResultSet Keys = stmt.getGeneratedKeys();
            if (Keys.next()) {
                int idGenere = Keys.getInt(1);
                emprunt.setId(idGenere);
            }

            stmt.close();
            System.out.println("Emprunt ajouté avec succès!");

    }

    public static Emprunt findById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getInstance();
        String sql = "SELECT * FROM emprunt WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return mapResultSet(rs);
        }
        return null;
    }

    public static List<Emprunt> findByMembre(int membreId) throws SQLException {
        Connection conn = DatabaseConnection.getInstance();
        String sql = "SELECT * FROM emprunt WHERE membre_id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, membreId);
        ResultSet rs = stmt.executeQuery();
        List<Emprunt> emprunts = new ArrayList<>();
        while (rs.next()) {
            emprunts.add(mapResultSet(rs));
        }
        return emprunts;
    }

    public static List<Emprunt> findEnCours() throws SQLException {
        Connection conn = DatabaseConnection.getInstance();
        String sql = "SELECT * FROM emprunt WHERE statut = 'EN_COURS'";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        List<Emprunt> emprunts = new ArrayList<>();
        while (rs.next()) {
            emprunts.add(mapResultSet(rs));
        }
        return emprunts;
    }

    public static void retourner(int empruntId, java.util.Date dateRetour) throws SQLException {
        Connection conn = DatabaseConnection.getInstance();
        String sql = "UPDATE emprunt SET date_retour_effective = ?, statut = 'TERMINE' WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setDate(1, new java.sql.Date(dateRetour.getTime()));
        stmt.setInt(2, empruntId);
        stmt.executeUpdate();

        stmt.close();
        System.out.println("Retour enregistré avec succès!");
    }

    private static Emprunt mapResultSet(ResultSet rs) throws SQLException {
        Emprunt emprunt = new Emprunt(
            rs.getInt("id"),
            rs.getInt("membre_id"),
            rs.getInt("exemplaire_id")
        );
        emprunt.setDateEmprunt(rs.getDate("date_emprunt").toLocalDate());
        emprunt.setDateRetourPrevue(rs.getDate("date_retour_prevue").toLocalDate());
        // emprunt.setDateRetourEffective(rs.getDate("date_retour_effective").toLocalDate());
        emprunt.setStatut(EnumStatutEmprunt.valueOf(rs.getString("statut")));
        if (rs.getDate("date_retour_effective") != null) {
            emprunt.setDateRetourEffective(rs.getDate("date_retour_effective").toLocalDate());
        }
        return emprunt;
    }

    public static List<Emprunt> getEmpruntsEnCours(int id){
        List<Emprunt> empruntsEnCours = new ArrayList<>();
        try{
            Connection conn = DatabaseConnection.getInstance();
            String sql = "SELECT * FROM emprunt WHERE membre_id = ? AND statut = 'EN_COURS'";


            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1,id);

            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                empruntsEnCours.add(mapResultSet(rs));
            }
            return empruntsEnCours;
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
            return empruntsEnCours;
        }
        

    }
}
