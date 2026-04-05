package requetes;

import config.DatabaseConnection;
import enums.EnumStatutLivraison;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import models.Livraison;

public class LivraisonDB {

    public static void save(Livraison l) {
        String sql = "INSERT INTO livraison (vehicule_id, annexe_depart_id, annexe_arrivee_id, date_depart, statut) VALUES (?, ?, ?, ?, ?::enum_statut_livraison)";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, l.getVehiculeId());
            ps.setInt(2, l.getAnnexeDepartId());
            ps.setInt(3, l.getAnnexeArriveeId());
            ps.setDate(4, Date.valueOf(l.getDateDepart()));
            ps.setString(5, l.getStatut().name());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                l.setId(keys.getInt(1));
            }
            ps.close();
        } catch (Exception e) {
            System.out.println("Erreur save livraison : " + e.getMessage());
        }
    }

    public static void demarrer(int id) {
        String sql = "UPDATE livraison SET statut = 'EN_COURS'::enum_statut_livraison, date_depart = ? WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDate(1, Date.valueOf(LocalDate.now()));
            ps.setInt(2, id);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            System.out.println("Erreur demarrer livraison : " + e.getMessage());
        }
    }

    public static void finaliser(int id) {
        String sql = "UPDATE livraison SET statut = 'TERMINEE'::enum_statut_livraison, date_arrivee = ? WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDate(1, Date.valueOf(LocalDate.now()));
            ps.setInt(2, id);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            System.out.println("Erreur finaliser livraison : " + e.getMessage());
        }
    }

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
                    rs.getDate("date_depart").toLocalDate(),
                    EnumStatutLivraison.valueOf(rs.getString("statut"))
                );
                if (rs.getDate("date_arrivee") != null) {
                    l.setDateArrivee(rs.getDate("date_arrivee").toLocalDate());
                }
                livraisons.add(l);
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            System.out.println("Erreur findByVehicule : " + e.getMessage());
        }
        return livraisons;
    }
}