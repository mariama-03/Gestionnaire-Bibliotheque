import config.DatabaseConnection;
import enums.EnumEtatLivre;
import enums.EnumTypeTransaction;
import models.*;
import requetes.*;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

/**
 * Point d'entrée du programme.
 * Orchestre le scénario complet - ne contient aucune requête SQL directe.
 *
 * IMPORTANT : ce fichier dépend de toutes les branches (M1 à M4).
 * Il doit être assemblé APRÈS le merge de toutes les branches.
 */
public class Main {

    public static void main(String[] args) {
        try {
            DatabaseConnection.getInstance();
            titre("SYSTEME DE GESTION DE BIBLIOTHEQUE MUNICIPALE");

            // ═══════════════════════════════════════════════════════════
            // ETAPE 1 : Catalogue initial - livres + exemplaires par annexe
            // ═══════════════════════════════════════════════════════════
            section("1. CATALOGUE INITIAL");
            List<Livre> livres = LivreDB.findAll();
            for (Livre l : livres) System.out.println("  " + l);
            System.out.println("--> " + livres.size() + " livres en catalogue");

            // ═══════════════════════════════════════════════════════════
            // ETAPE 2 : Inscrire un nouveau membre
            // ═══════════════════════════════════════════════════════════
            section("2. INSCRIPTION D'UN NOUVEAU MEMBRE");
            Membre nouveauMembre = new Membre("Diop", "Abdou");
            int membreId = MembreDB.save(nouveauMembre);
            Membre membre = MembreDB.findById(membreId);
            System.out.println("--> Membre inscrit : " + membre);

            // ═══════════════════════════════════════════════════════════
            // ETAPE 3 : Emprunter 2 exemplaires + affichage état
            // ═══════════════════════════════════════════════════════════
            section("3. EMPRUNTS");
            if (membre.peutEmprunter()) {
                List<Exemplaire> disponibles = ExemplaireDB.findDisponibles();
                Exemplaire ex1 = disponibles.get(0);
                Exemplaire ex2 = disponibles.get(1);

                Emprunt emp1 = new Emprunt(membreId, ex1.getId(),
                        LocalDate.now(), LocalDate.now().plusDays(30));
                EmpruntDB.save(emp1);
                ExemplaireDB.setEtat(ex1.getId(), EnumEtatLivre.EMPRUNTE);
                System.out.println("  Exemplaire #" + ex1.getId() + " : DISPONIBLE -> EMPRUNTE");

                Emprunt emp2 = new Emprunt(membreId, ex2.getId(),
                        LocalDate.now(), LocalDate.now().plusDays(30));
                EmpruntDB.save(emp2);
                ExemplaireDB.setEtat(ex2.getId(), EnumEtatLivre.EMPRUNTE);
                System.out.println("  Exemplaire #" + ex2.getId() + " : DISPONIBLE -> EMPRUNTE");

                System.out.println("--> 2 emprunts enregistrés pour "
                        + membre.getPrenom() + " " + membre.getNom());
            } else {
                System.out.println("--> Emprunt bloqué : solde d'amendes > 0");
            }

            // ═══════════════════════════════════════════════════════════
            // ETAPE 4 : Retour en retard -> amende automatique
            // Emprunt #1 : prévu le 2026-03-10, aujourd'hui = 2026-04-03 -> retard
            // ═══════════════════════════════════════════════════════════
            section("4. RETOUR EN RETARD + AMENDE AUTOMATIQUE");
            Emprunt empruntRetard = EmpruntDB.findById(1);
            LocalDate dateRetour  = LocalDate.now();
            int joursRetard       = empruntRetard.calculerJoursRetard(dateRetour);
            double tarif          = 100.0;   // 100 FCFA par jour de retard
            double montantAmende  = joursRetard * tarif;

            System.out.println("  Retard : " + joursRetard + " jours | Amende : "
                    + montantAmende + " FCFA");

            Amende amende   = new Amende(empruntRetard.getId(), dateRetour, montantAmende);
            int amendeId    = AmendeDB.save(amende);

            EmpruntDB.retourner(empruntRetard.getId(), dateRetour);
            ExemplaireDB.setEtat(empruntRetard.getExemplaireId(), EnumEtatLivre.DISPONIBLE);
            System.out.println("  Exemplaire #" + empruntRetard.getExemplaireId()
                    + " : EMPRUNTE -> DISPONIBLE");
            System.out.println("--> Amende générée automatiquement (ID: " + amendeId + ")");

            // ═══════════════════════════════════════════════════════════
            // ETAPE 5 : Encaisser l'amende + historique caisse
            // ═══════════════════════════════════════════════════════════
            section("5. PAIEMENT AMENDE + CAISSE");
            double soldeAvant = CaisseDB.getSolde();
            System.out.println("  Solde avant : " + soldeAvant + " FCFA");

            AmendeDB.payer(amendeId);
            CaisseDB.updateSolde(soldeAvant + montantAmende);
            MembreDB.updateSoldeAmendes(empruntRetard.getMembreId(), 0.0);

            Transaction tx = new Transaction(1, amendeId, montantAmende, dateRetour,
                    EnumTypeTransaction.AMENDE,
                    "Amende retard - Emprunt #" + empruntRetard.getId());
            TransactionDB.save(tx);

            System.out.println("  Solde après  : " + CaisseDB.getSolde() + " FCFA");
            System.out.println("--> Amende payée, solde membre remis à zéro");
            System.out.println("\n  --- Historique de la caisse ---");
            CaisseDB.afficherHistorique();

            // ═══════════════════════════════════════════════════════════
            // ETAPE 6 : Livraison inter-annexes -> finalisation
            // ═══════════════════════════════════════════════════════════
            section("6. LIVRAISON INTER-ANNEXES");
            List<Vehicule> vehiculesDisponibles = VehiculeDB.findDisponibles();
            Vehicule vehicule = vehiculesDisponibles.get(0);

            Livraison livraison = new Livraison(vehicule.getId(), 1, 3, LocalDate.now());
            int livraisonId     = LivraisonDB.save(livraison);

            Exemplaire exLivraison = ExemplaireDB.findById(5);
            LivraisonExemplaireDB.ajouterExemplaire(livraisonId, exLivraison.getId());
            System.out.println("  Livraison #" + livraisonId + " | Véhicule : "
                    + vehicule.getImmatriculation() + " | Annexe 1 -> Annexe 3");

            LivraisonDB.finaliser(livraisonId, LocalDate.now());
            ExemplaireDB.updateAnnexe(exLivraison.getId(), 3);
            System.out.println("--> Livraison finalisée, exemplaire #"
                    + exLivraison.getId() + " transféré vers Annexe 3");

            // ═══════════════════════════════════════════════════════════
            // ETAPE 7 : Mesure capteur hors limite -> alerte  [M5]
            // ═══════════════════════════════════════════════════════════
            section("7. SURVEILLANCE ENVIRONNEMENTALE");
            List<CapteurEnvironnement> capteurs = CapteurDB.findAll();
            System.out.println("  " + capteurs.size() + " capteurs actifs");

            // Simulation : on dépasse le seuil max du premier capteur
            CapteurEnvironnement capteur = capteurs.get(0);
            double valeurHorsLimite      = capteur.getSeuilMax() + 3.0;
            capteur.mesurer(valeurHorsLimite);
            CapteurDB.updateValeur(capteur.getId(), valeurHorsLimite);
            System.out.println("  Mesure simulée : " + capteur);

            if (capteur.estHorsLimite()) {
                AlerteConservation alerte = new AlerteConservation(
                        capteur.getId(),
                        capteur.getValeurActuelle(),
                        capteur.getTypeAlerte()
                );
                int alerteId = AlerteDB.save(alerte);
                System.out.println("--> ALERTE GÉNÉRÉE (ID: " + alerteId + ") : " + alerte);
            }

            // ═══════════════════════════════════════════════════════════
            // ETAPE 8 : Traiter les alertes + état final du système  [M5]
            // ═══════════════════════════════════════════════════════════
            section("8. TRAITEMENT DES ALERTES");
            List<AlerteConservation> nonTraitees = AlerteDB.findNonTraitees();
            System.out.println("  Alertes en attente : " + nonTraitees.size());

            for (AlerteConservation a : nonTraitees) {
                AlerteDB.traiter(a.getId());
                a.traiter();
                System.out.println("  -> Traitée : " + a);
            }

            System.out.println("\n  --- État final du système ---");
            System.out.println("  Emprunts en cours    : " + EmpruntDB.findEnCours().size());
            System.out.println("  Alertes en attente   : " + AlerteDB.findNonTraitees().size());
            System.out.println("  Capteurs hors limite : " + CapteurDB.findHorsLimite().size());
            System.out.println("  Solde caisse         : " + CaisseDB.getSolde() + " FCFA");

            titre("SCENARIO TERMINE AVEC SUCCES");

        } catch (SQLException e) {
            System.out.println("Erreur SQL : " + e.getMessage());
            e.printStackTrace();
        } finally {
            // ETAPE 9 : Fermeture de la connexion
            DatabaseConnection.close();
        }
    }

    // ─── Helpers d'affichage ──────────────────────────────────────────────────

    private static void titre(String texte) {
        String sep = "=".repeat(55);
        System.out.println("\n" + sep);
        System.out.println("  " + texte);
        System.out.println(sep);
    }

    private static void section(String texte) {
        System.out.println("\n=== " + texte + " ===");
    }
}
