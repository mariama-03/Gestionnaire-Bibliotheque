package requetes;

import config.DatabaseConnection;
import enums.EnumEtatVoiture;
import models.Vehicule;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class VehiculeDB {

    private Connection conn;

    public VehiculeDB() {
        try {
            this.conn = DatabaseConnection.getInstance();
        } catch (Exception e) {
            System.out.println("Erreur connexion : " + e.getMessage());
        }
    }

    // Ajouter un véhicule
    public void save(Vehicule v) {
        String sql = "INSERT INTO vehicule (immatriculation, capacite, etat) VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, v.getImmatriculation());
            ps.setInt(2, v.getCapacite());
            ps.setString(3, v.getEtat().name());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erreur save vehicule : " + e.getMessage());
        }
    }

    // Récupérer tous les véhicules
    public List<Vehicule> findAll() {
        List<Vehicule> vehicules = new ArrayList<>();
        String sql = "SELECT * FROM vehicule";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Vehicule v = new Vehicule(
                    rs.getInt("id"),
                    rs.getString("immatriculation"),
                    rs.getInt("capacite")
                );
                vehicules.add(v);
            }
        } catch (Exception e) {
            System.out.println("Erreur findAll vehicule : " + e.getMessage());
        }
        return vehicules;
    }

    // Récupérer les véhicules disponibles
    public List<Vehicule> findDisponibles() {
        List<Vehicule> vehicules = new ArrayList<>();
        String sql = "SELECT * FROM vehicule WHERE etat = 'DISPONIBLE'";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Vehicule v = new Vehicule(
                    rs.getInt("id"),
                    rs.getString("immatriculation"),
                    rs.getInt("capacite")
                );
                vehicules.add(v);
            }
        } catch (Exception e) {
            System.out.println("Erreur findDisponibles : " + e.getMessage());
        }
        return vehicules;
    }

    // Changer l'état d'un véhicule
    public void setEtat(int id, EnumEtatVoiture etat) {
        String sql = "UPDATE vehicule SET etat = ? WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, etat.name());
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erreur setEtat vehicule : " + e.getMessage());
        }
    }
}