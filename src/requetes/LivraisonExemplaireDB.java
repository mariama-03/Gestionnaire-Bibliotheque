package requetes;

import config.DatabaseConnection;
import models.LivraisonExemplaire;
import models.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class LivraisonExemplaireDB {

    // Ajouter un exemplaire à une livraison
    public static void ajouterExemplaire(LivraisonExemplaire le) {
        String sqlCount = "SELECT COUNT(*) FROM livraison_exemplaire WHERE livraison_id = ?";
        String sqlCapacite = "SELECT v.capacite FROM vehicule v JOIN livraison l ON l.vehicule_id = v.id WHERE l.id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();

            // Vérifier combien d'exemplaires sont déjà dans la livraison
            PreparedStatement psCount = conn.prepareStatement(sqlCount);
            psCount.setInt(1, le.getLivraisonId());
            ResultSet rsCount = psCount.executeQuery();
            rsCount.next();
            int nbExemplaires = rsCount.getInt(1);

            // Récupérer la capacité du véhicule
            PreparedStatement psCap = conn.prepareStatement(sqlCapacite);
            psCap.setInt(1, le.getLivraisonId());
            ResultSet rsCap = psCap.executeQuery();
            rsCap.next();
            int capacite = rsCap.getInt(1);

            // Bloquer si capacité dépassée
            if (nbExemplaires >= capacite) {
                throw new Exception("Capacité du véhicule dépassée !");
            }

            // Ajouter l'exemplaire
            String sql = "INSERT INTO livraison_exemplaire (livraison_id, exemplaire_id, etat_reception) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, le.getLivraisonId());
            ps.setInt(2, le.getExemplaireId());
            ps.setString(3, le.getEtatReception().name());
            ps.executeUpdate();

             ResultSet Keys = ps.getGeneratedKeys();
            if (Keys.next()) {
                int idgenere = Keys.getInt(1);
                le.setId(idgenere);
            }
    
        } catch (Exception e) {
            System.out.println("Erreur ajouterExemplaire : " + e.getMessage());
        }
    }

    // Marquer un exemplaire comme reçu → mettre etat_reception à BON_ETAT
    public static void marquerRecu(int id) {
        String sql = "UPDATE livraison_exemplaire SET etat_reception = 'BON_ETAT' WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erreur marquerRecu : " + e.getMessage());
        }
    }

    // Marquer un exemplaire comme endommagé
    public static void marquerEndommage(int id) {
        String sql = "UPDATE livraison_exemplaire SET etat_reception = 'ENDOMMAGE' WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erreur marquerEndommage : " + e.getMessage());
        }
    }
}