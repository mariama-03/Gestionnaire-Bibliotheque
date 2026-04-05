package requetes;

import config.DatabaseConnection;
import java.sql.*;
import models.LivraisonExemplaire;

public class LivraisonExemplaireDB {

    public static void ajouterExemplaire(LivraisonExemplaire le) {
        String sqlCount    = "SELECT COUNT(*) FROM livraison_exemplaire WHERE livraison_id = ?";
        String sqlCapacite = "SELECT v.capacite FROM vehicule v JOIN livraison l ON l.vehicule_id = v.id WHERE l.id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();

            // Compter les exemplaires déjà dans la livraison
            PreparedStatement psCount = conn.prepareStatement(sqlCount);
            psCount.setInt(1, le.getLivraisonId());
            ResultSet rsCount = psCount.executeQuery();
            rsCount.next();
            int nbExemplaires = rsCount.getInt(1);
            rsCount.close();
            psCount.close();

            // Récupérer la capacité du véhicule
            PreparedStatement psCap = conn.prepareStatement(sqlCapacite);
            psCap.setInt(1, le.getLivraisonId());
            ResultSet rsCap = psCap.executeQuery();
            rsCap.next();
            int capacite = rsCap.getInt(1);
            rsCap.close();
            psCap.close();

            // Bloquer si capacité dépassée
            if (nbExemplaires >= capacite) {
                throw new Exception("Capacite du vehicule depassee !");
            }

            // Insérer l'exemplaire — pas de RETURN_GENERATED_KEYS (clé composite)
            String sql = "INSERT INTO livraison_exemplaire (livraison_id, exemplaire_id, etat_reception) "
                       + "VALUES (?, ?, ?::enum_etat_reception)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, le.getLivraisonId());
            ps.setInt(2, le.getExemplaireId());
            // etat_reception peut être null pendant le transport
            if (le.getEtatReception() != null) {
                ps.setString(3, le.getEtatReception().name());
            } else {
                ps.setNull(3, Types.OTHER);
            }
            ps.executeUpdate();
            ps.close();

        } catch (Exception e) {
            System.out.println("Erreur ajouterExemplaire : " + e.getMessage());
        }
    }

    // Clé primaire composite → on passe les deux ids
    public static void marquerRecu(int livraisonId, int exemplaireId) {
        String sql = "UPDATE livraison_exemplaire SET etat_reception = 'BON'::enum_etat_reception "
                   + "WHERE livraison_id = ? AND exemplaire_id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, livraisonId);
            ps.setInt(2, exemplaireId);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            System.out.println("Erreur marquerRecu : " + e.getMessage());
        }
    }

    public static void marquerEndommage(int livraisonId, int exemplaireId) {
        String sql = "UPDATE livraison_exemplaire SET etat_reception = 'ENDOMMAGE'::enum_etat_reception "
                   + "WHERE livraison_id = ? AND exemplaire_id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, livraisonId);
            ps.setInt(2, exemplaireId);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            System.out.println("Erreur marquerEndommage : " + e.getMessage());
        }
    }
}