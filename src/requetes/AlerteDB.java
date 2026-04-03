package requetes;

import config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import models.AlerteConservation;

public class AlerteDB {

    // Construit un objet à partir d'une ligne ResultSet
    private static AlerteConservation fromResultSet(ResultSet rs) throws SQLException {
        return new AlerteConservation(
                rs.getInt("id"),
                rs.getInt("capteur_id"),
                rs.getDouble("valeur_mesuree"),
                rs.getString("type_alerte"),
                rs.getTimestamp("horodatage").toLocalDateTime(),
                rs.getBoolean("traitee")
        );
    }

    // Insère une nouvelle alerte et retourne l'id généré
    public static int save(AlerteConservation alerte) throws SQLException {
        String sql = "INSERT INTO alerte_conservation (capteur_id, valeur_mesuree, type_alerte) " +
                     "VALUES (?, ?, ?) RETURNING id";
        Connection conn = DatabaseConnection.getInstance();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, alerte.getCapteurId());
            ps.setDouble(2, alerte.getValeurMesuree());
            ps.setString(3, alerte.getTypeAlerte());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    alerte.setId(id);
                    return id;
                }
            }
        }
        return -1;
    }

    // Retourne toutes les alertes (plus récentes en premier)
    public static List<AlerteConservation> findAll() throws SQLException {
        List<AlerteConservation> liste = new ArrayList<>();
        Connection conn = DatabaseConnection.getInstance();
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM alerte_conservation ORDER BY horodatage DESC");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) liste.add(fromResultSet(rs));
        }
        return liste;
    }

    // Retourne uniquement les alertes non traitées
    public static List<AlerteConservation> findNonTraitees() throws SQLException {
        List<AlerteConservation> liste = new ArrayList<>();
        Connection conn = DatabaseConnection.getInstance();
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM alerte_conservation WHERE traitee = FALSE ORDER BY horodatage DESC");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) liste.add(fromResultSet(rs));
        }
        return liste;
    }

    // Marque une alerte comme traitée en BDD
    public static void traiter(int alerteId) throws SQLException {
        Connection conn = DatabaseConnection.getInstance();
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE alerte_conservation SET traitee = TRUE WHERE id = ?")) {
            ps.setInt(1, alerteId);
            ps.executeUpdate();
        }
    }
}
