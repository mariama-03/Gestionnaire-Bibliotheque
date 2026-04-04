package requetes;

import config.DatabaseConnection;
import models.CapteurEnvironnement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CapteurDB {

    // Construit un objet à partir d'une ligne ResultSet
    private static CapteurEnvironnement fromResultSet(ResultSet rs) throws SQLException {
        return new CapteurEnvironnement(
                rs.getInt("id"),
                rs.getInt("annexe_id"),
                rs.getString("type"),
                rs.getDouble("valeur_actuelle"),
                rs.getDouble("seuil_min"),
                rs.getDouble("seuil_max")
        );
    }

    // Retourne tous les capteurs
    public static List<CapteurEnvironnement> findAll() throws SQLException {
        List<CapteurEnvironnement> liste = new ArrayList<>();
        Connection conn = DatabaseConnection.getInstance();
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM capteur_environnement ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) liste.add(fromResultSet(rs));
        }
        return liste;
    }

    // Retourne les capteurs d'une annexe
    public static List<CapteurEnvironnement> findByAnnexe(int annexeId) throws SQLException {
        List<CapteurEnvironnement> liste = new ArrayList<>();
        Connection conn = DatabaseConnection.getInstance();
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM capteur_environnement WHERE annexe_id = ?")) {
            ps.setInt(1, annexeId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) liste.add(fromResultSet(rs));
            }
        }
        return liste;
    }

    // Met à jour la valeur actuelle d'un capteur en BDD
    public static void updateValeur(int capteurId, double valeur) throws SQLException {
        Connection conn = DatabaseConnection.getInstance();
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE capteur_environnement SET valeur_actuelle = ? WHERE id = ?")) {
            ps.setDouble(1, valeur);
            ps.setInt(2, capteurId);
            ps.executeUpdate();
        }
    }

    // Insère un nouveau capteur en BDD et retourne l'objet avec son id généré
    public static CapteurEnvironnement insert(int annexeId, String type,
                                              double valeurActuelle,
                                              double seuilMin, double seuilMax) throws SQLException {
        Connection conn = DatabaseConnection.getInstance();
        String sql = "INSERT INTO capteur_environnement (annexe_id, type, valeur_actuelle, seuil_min, seuil_max) " +
                     "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, annexeId);
            ps.setString(2, type.toUpperCase());
            ps.setDouble(3, valeurActuelle);
            ps.setDouble(4, seuilMin);
            ps.setDouble(5, seuilMax);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int idGenere = keys.getInt(1);
                    return new CapteurEnvironnement(idGenere, annexeId, type.toUpperCase(),
                                                    valeurActuelle, seuilMin, seuilMax);
                }
            }
        }
        throw new SQLException("Échec de l'insertion : aucun id généré.");
    }

    // Supprime un capteur par son id
    public static void delete(int capteurId) throws SQLException {
        Connection conn = DatabaseConnection.getInstance();
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM capteur_environnement WHERE id = ?")) {
            ps.setInt(1, capteurId);
            ps.executeUpdate();
        }
    }

    // Retourne les capteurs dont la valeur est hors limites
    public static List<CapteurEnvironnement> findHorsLimite() throws SQLException {
        List<CapteurEnvironnement> liste = new ArrayList<>();
        Connection conn = DatabaseConnection.getInstance();
        String sql = "SELECT * FROM capteur_environnement " +
                     "WHERE valeur_actuelle IS NOT NULL " +
                     "  AND (valeur_actuelle < seuil_min OR valeur_actuelle > seuil_max)";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) liste.add(fromResultSet(rs));
        }
        return liste;
    }
}
