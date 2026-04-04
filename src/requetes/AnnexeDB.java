package requetes;

import config.DatabaseConnection;
import models.Annexe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AnnexeDB {

    // Récupérer toutes les annexes
    public static List<Annexe> findAll() {
        List<Annexe> annexes = new ArrayList<>();
        String sql = "SELECT * FROM annexe";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Annexe a = new Annexe(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("adresse")
                );
                annexes.add(a);
            }
        } catch (Exception e) {
            System.out.println("Erreur findAll annexe : " + e.getMessage());
        }
        return annexes;
    }

    // Récupérer une annexe par son id
    public static Annexe findById(int id) {
        String sql = "SELECT * FROM annexe WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Annexe(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("adresse")
                );
            }
        } catch (Exception e) {
            System.out.println("Erreur findById annexe : " + e.getMessage());
        }
        return null;
    }

    // Récupérer le nombre d'exemplaires disponibles dans une annexe
    public static int getExemplairesDisponibles(int annexeId) {
        String sql = "SELECT COUNT(*) FROM exemplaire WHERE annexe_id = ? AND etat = 'DISPONIBLE'";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, annexeId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("Erreur getExemplairesDisponibles : " + e.getMessage());
        }
        return 0;
    }
}