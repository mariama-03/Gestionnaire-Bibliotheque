package requetes;
import config.DatabaseConnection;
import models.LivraisonExemplaire;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LivraisonExemplaireDB {

    private Connection conn;

    public LivraisonExemplaireDB() {
        try {
            this.conn = DatabaseConnection.getInstance();
        } catch (Exception e) {
            System.out.println("Erreur connexion : " + e.getMessage());
        }
    }

    // Ajouter un exemplaire à une livraison
    public void ajouterExemplaire(LivraisonExemplaire le) {
    String sqlCount = "SELECT COUNT(*) FROM livraison_exemplaire WHERE livraison_id = ?";
    String sqlCapacite = "SELECT v.capacite FROM vehicule v JOIN livraison l ON l.vehicule_id = v.id WHERE l.id = ?";
    try {
        // Vérifier combien d'exemplaires sont déjà dans la livraison
        PreparedStatement psCount = conn.prepareStatement(sqlCount);
        psCount.setInt(1, le.getLivraison().getId());
        ResultSet rsCount = psCount.executeQuery();
        rsCount.next();
        int nbExemplaires = rsCount.getInt(1);

        // Récupérer la capacité du véhicule
        PreparedStatement psCap = conn.prepareStatement(sqlCapacite);
        psCap.setInt(1, le.getLivraison().getId());
        ResultSet rsCap = psCap.executeQuery();
        rsCap.next();
        int capacite = rsCap.getInt(1);

        // Bloquer si capacité dépassée
        if (nbExemplaires >= capacite) {
            throw new Exception("Capacité du véhicule dépassée !");
        }

        // Ajouter l'exemplaire normalement
        String sql = "INSERT INTO livraison_exemplaire (livraison_id, exemplaire_id, etat_reception, recu) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, le.getLivraison().getId());
        ps.setInt(2, le.getExemplaireId());
        ps.setString(3, le.getEtatReception().name());
        ps.setBoolean(4, le.isRecu());
        ps.executeUpdate();

    } catch (Exception e) {
        System.out.println("Erreur ajouterExemplaire : " + e.getMessage());
    }
}

    // Marquer un exemplaire comme reçu
    public void marquerRecu(int id) {
        String sql = "UPDATE livraison_exemplaire SET recu = true WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erreur marquerRecu : " + e.getMessage());
        }
    }

    // Marquer un exemplaire comme endommagé
    public void marquerEndommage(int id) {
        String sql = "UPDATE livraison_exemplaire SET etat_reception = 'ENDOMMAGE' WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erreur marquerEndommage : " + e.getMessage());
        }
    }
}