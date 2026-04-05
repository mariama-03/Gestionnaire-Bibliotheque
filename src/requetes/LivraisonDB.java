package requetes;

import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import models.Livraison;

public class LivraisonDB {

    // Ajouter une livraison
    public static void save(Livraison l) {
        String sql = "INSERT INTO livraison (vehicule_id, annexe_depart_id, annexe_arrivee_id, date_depart, statut::enum_statut_livraison) VALUES (?, ?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, l.getVehiculeId());
            ps.setInt(2, l.getAnnexeDepartId());
            ps.setInt(3, l.getAnnexeArriveeId());
            ps.setDate(4, java.sql.Date.valueOf(l.getDateDepart()));
            ps.setString(5, l.getStatut().name());
            ps.executeUpdate();

            ResultSet Keys = ps.getGeneratedKeys();
            if (Keys.next()) {
                int idgenere = Keys.getInt(1);
                l.setId(idgenere);
            }
            ps.close();
    
        } catch (Exception e) {
            System.out.println("Erreur save livraison : " + e.getMessage());
        }
    }

    // Démarrer une livraison
    public static void demarrer(int id) {
        String sql = "UPDATE livraison SET statut = 'EN_COURS', date_depart = ? WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDate(1, java.sql.Date.valueOf(LocalDate.now()));
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erreur demarrer livraison : " + e.getMessage());
        }
    }

    // Finaliser une livraison
    public static void finaliser(int id) {
        String sql = "UPDATE livraison SET statut = 'TERMINEE' WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erreur finaliser livraison : " + e.getMessage());
        }
    }

    // Récupérer les livraisons par véhicule
    public static List<Livraison> findByVehicule(int vehiculeId) {
        List<Livraison> livraisons = new ArrayList<>();
        String sql = "SELECT * FROM livraison WHERE vehicule_id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, vehiculeId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Livraison l = new Livraison(
                    rs.getInt("id"),
                    rs.getInt("vehicule_id"),
                    rs.getInt("annexe_depart_id"),
                    rs.getInt("annexe_arrivee_id"),
                    rs.getDate("date_depart").toLocalDate()
                );
                if(rs.getDate("date_depart") != null){
                    l.setDateArrivee(rs.getDate("date_depart").toLocalDate());
                }
                livraisons.add(l);
            }
        } catch (Exception e) {
            System.out.println("Erreur findByVehicule : " + e.getMessage());
        }
        return livraisons;
    }
}