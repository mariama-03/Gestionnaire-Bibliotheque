import config.DatabaseConnection;
import models.AlerteConservation;
import models.CapteurEnvironnement;
import requetes.AlerteDB;
import requetes.CapteurDB;

import java.sql.SQLException;
import java.util.List;

public class TestM5 {

    public static void main(String[] args) {
        try {
            DatabaseConnection.getInstance();

            // ── 1. Lire tous les capteurs depuis la BDD ──────────────────
            System.out.println("=== Capteurs en base ===");
            List<CapteurEnvironnement> capteurs = CapteurDB.findAll();
            for (CapteurEnvironnement c : capteurs) System.out.println("  " + c);

            // ── 2. Simuler une mesure hors limite sur le 1er capteur ─────
            System.out.println("\n=== Simulation mesure hors limite ===");
            CapteurEnvironnement capteur = capteurs.get(0);
            capteur.mesurer(capteur.getSeuilMax() + 5.0);
            CapteurDB.updateValeur(capteur.getId(), capteur.getValeurActuelle());
            System.out.println("  Capteur mis à jour : " + capteur);
            System.out.println("  Hors limite ? " + capteur.estHorsLimite());
            System.out.println("  Type d'alerte    : " + capteur.getTypeAlerte());

            // ── 3. Générer une alerte si hors limite ─────────────────────
            System.out.println("\n=== Génération alerte ===");
            if (capteur.estHorsLimite()) {
                AlerteConservation alerte = new AlerteConservation(
                        capteur.getId(), capteur.getValeurActuelle(), capteur.getTypeAlerte());
                int id = AlerteDB.save(alerte);
                System.out.println("  Alerte sauvegardée (ID: " + id + ") : " + alerte);
            }

            // ── 4. Afficher les alertes non traitées ─────────────────────
            System.out.println("\n=== Alertes non traitées ===");
            List<AlerteConservation> nonTraitees = AlerteDB.findNonTraitees();
            for (AlerteConservation a : nonTraitees) System.out.println("  " + a);

            // ── 5. Traiter toutes les alertes ─────────────────────────────
            System.out.println("\n=== Traitement des alertes ===");
            for (AlerteConservation a : nonTraitees) {
                AlerteDB.traiter(a.getId());
                a.traiter();
                System.out.println("  Traitée : " + a);
            }

            // ── 6. Vérification finale ────────────────────────────────────
            System.out.println("\n=== Etat final ===");
            System.out.println("  Capteurs hors limite : " + CapteurDB.findHorsLimite().size());
            System.out.println("  Alertes en attente   : " + AlerteDB.findNonTraitees().size());

        } catch (SQLException e) {
            System.out.println("Erreur SQL : " + e.getMessage());
        } finally {
            DatabaseConnection.close();
        }
    }
}
