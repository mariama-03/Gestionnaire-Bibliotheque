package requetes;

import config.DatabaseConnection;
//import enums.EnumStatutLivraison;
import models.Annexe;
import models.Livraison;
import models.Vehicule;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LivraisonDB {

    private Connection conn;

    public LivraisonDB() {
        try {
            this.conn = DatabaseConnection.getInstance();
        } catch (Exception e) {
            System.out.println("Erreur connexion : " + e.getMessage());
        }
    }

    // Ajouter une livraison
    public void save(Livraison l) {
        String sql = "INSERT INTO livraison (vehicule_id, annexe_depart_id, annexe_arrivee_id, date_retour_prevue, statut) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, l.getVehicule().getId());
            ps.setInt(2, l.getAnnexeDepart().getId());
            ps.setInt(3, l.getAnnexeArrivee().getId());
            ps.setDate(4, java.sql.Date.valueOf(l.getDateRetourPrevue()));
            ps.setString(5, l.getStatut().name());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erreur save livraison : " + e.getMessage());
        }
    }

    // Démarrer une livraison
    public void demarrer(int id) {
        String sql = "UPDATE livraison SET date_depart = ? WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDate(1, java.sql.Date.valueOf(LocalDate.now()));
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erreur demarrer livraison : " + e.getMessage());
        }
    }

    // Finaliser une livraison
    public void finaliser(int id) {
        String sql = "UPDATE livraison SET statut = 'TERMINEE' WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erreur finaliser livraison : " + e.getMessage());
        }
    }

    // Récupérer les livraisons par véhicule
    public List<Livraison> findByVehicule(int vehiculeId) {
        List<Livraison> livraisons = new ArrayList<>();
        String sql = "SELECT * FROM livraison WHERE vehicule_id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, vehiculeId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                AnnexeDB annexeDB = new AnnexeDB();
                VehiculeDB vehiculeDB = new VehiculeDB();
                Annexe depart = annexeDB.findById(rs.getInt("annexe_depart_id"));
                Annexe arrivee = annexeDB.findById(rs.getInt("annexe_arrivee_id"));
                Vehicule vehicule = vehiculeDB.findAll().stream()
                        .filter(v -> v.getId() == vehiculeId)
                        .findFirst().orElse(null);
                Livraison l = new Livraison(
                    rs.getInt("id"),
                    vehicule,
                    depart,
                    arrivee,
                    rs.getDate("date_retour_prevue").toLocalDate()
                );
                livraisons.add(l);
            }
        } catch (Exception e) {
            System.out.println("Erreur findByVehicule : " + e.getMessage());
        }
        return livraisons;
    }
}
