package requetes;

import config.DatabaseConnection;
import enums.EnumEtatVoiture;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import models.Vehicule;

public class VehiculeDB {

    public static void save(Vehicule v) {
        String sql = "INSERT INTO vehicule (immatriculation, capacite, etat) VALUES (?, ?, ?::enum_etat_voiture)";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, v.getImmatriculation());
            ps.setInt(2, v.getCapacite());
            ps.setString(3, v.getEtat().name());
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            System.out.println("Erreur save vehicule : " + e.getMessage());
        }
    }

    public static List<Vehicule> findAll() {
        List<Vehicule> vehicules = new ArrayList<>();
        String sql = "SELECT * FROM vehicule";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Vehicule v = new Vehicule(
                    rs.getInt("id"),
                    rs.getString("immatriculation"),
                    rs.getInt("capacite")
                );
                v.setEtat(EnumEtatVoiture.valueOf(rs.getString("etat")));
                vehicules.add(v);
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            System.out.println("Erreur findAll vehicule : " + e.getMessage());
        }
        return vehicules;
    }

    public static List<Vehicule> findDisponibles() {
        List<Vehicule> vehicules = new ArrayList<>();
        String sql = "SELECT * FROM vehicule WHERE etat = 'DISPONIBLE'::enum_etat_voiture";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Vehicule v = new Vehicule(
                    rs.getInt("id"),
                    rs.getString("immatriculation"),
                    rs.getInt("capacite")
                );
                v.setEtat(EnumEtatVoiture.valueOf(rs.getString("etat")));
                vehicules.add(v);
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            System.out.println("Erreur findDisponibles : " + e.getMessage());
        }
        return vehicules;
    }

    public static void setEtat(int id, EnumEtatVoiture etat) {
        String sql = "UPDATE vehicule SET etat = ?::enum_etat_voiture WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, etat.name());
            ps.setInt(2, id);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            System.out.println("Erreur setEtat vehicule : " + e.getMessage());
        }
    }
}