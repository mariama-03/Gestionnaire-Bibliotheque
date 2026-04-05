import config.DatabaseConnection;
import enums.*;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import models.*;
import requetes.*;


public class Main {

    // UTILITAIRES D'AFFICHAGE

    static void section(String titre) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  " + titre);
        System.out.println("=".repeat(60));
    }

    static void sousSection(String titre) {
        System.out.println("\n--- " + titre + " ---");
    }

    // POINT D'ENTRÉE
    public static void main(String[] args) {

        try {

            // ÉTAT INITIAL : Aperçu de la bibliothèque au démarrage

            section("ÉTAT INITIAL DE LA BIBLIOTHÈQUE");

            sousSection("Annexes");
            AnnexeDB.findAll().forEach(System.out::println);

            sousSection("Véhicules");
            VehiculeDB.findAll().forEach(System.out::println);

            sousSection("Catalogue : tous les livres");
            LivreDB.findAll().forEach(System.out::println);

            sousSection("Membres inscrits");
            MembreDB.findAll().forEach(System.out::println);

            sousSection("Solde initial de la caisse id=1");
            System.out.println("Solde : " + CaisseDB.getSolde(1) + " FCFA");


            // MODULE M1 — CATALOGUE
            // Auteur · Livre · Exemplaire
            section("MODULE M1 : CATALOGUE");

            // ── Auteurs ──
            sousSection("M1.1 : Ajout d'un nouvel auteur");
            Auteur nouvelAuteur = new Auteur("Sow", "Aminata", "Sénégalaise", "Romancière contemporaine.");
            AuteurDB.save(nouvelAuteur);
            System.out.println("Auteur ajouté : " + nouvelAuteur);

            sousSection("M1.1 : Lecture de l'auteur id=1 (Birago Diop)");
            System.out.println(AuteurDB.findById(1));

            sousSection("M1.1 : Liste complète des auteurs");
            AuteurDB.findAll().forEach(System.out::println);

            sousSection("M1.1 : Modification de la biographie de l'auteur ajouté");
            nouvelAuteur.setBiographie("Biographie mise à jour.");
            AuteurDB.update(nouvelAuteur);
            System.out.println("Biographie mise à jour pour id=" + nouvelAuteur.getId());

            sousSection("M1.1 : Suppression de l'auteur ajouté");
            AuteurDB.delete(nouvelAuteur.getId());
            System.out.println("Auteur supprimé. findById retourne : " + AuteurDB.findById(nouvelAuteur.getId()));

            // ── Livres ──
            sousSection("M1.2 : Ajout d'un nouveau livre");
            Livre nouveauLivre = new Livre("978-0-00-000001-0", "Livre de test", "Roman", 2024);
            LivreDB.save(nouveauLivre);
            System.out.println("Livre ajouté : " + nouveauLivre);

            sousSection("M1.2 : Ajout avec ISBN dupliqué (doit lever une exception)");
            try {
                LivreDB.save(new Livre("978-0-00-000001-0", "Doublon", "Roman", 2024));
            } catch (Exception e) {
                System.out.println("Exception attendue : " + e.getMessage());
            }

            sousSection("M1.2 : Lecture du livre id=1");
            System.out.println(LivreDB.findById(1));

            sousSection("M1.2 : Livres de l'auteur id=3 (Ousmane Sembène)");
            LivreDB.findByAuteur(3).forEach(System.out::println);

            sousSection("M1.2 : Nombre d'exemplaires du livre id=1");
            System.out.println("Exemplaires : " + LivreDB.findById(1).getNombreExemplaires());

            sousSection("M1.2 : Modification du genre du livre ajouté");
            nouveauLivre.setGenre("Nouvelle");
            LivreDB.update(nouveauLivre);
            System.out.println("Genre mis à jour : " + LivreDB.findById(nouveauLivre.getId()));

            sousSection("M1.2 : Suppression du livre ajouté");
            LivreDB.delete(nouveauLivre.getId());
            System.out.println("Livre supprimé. findById retourne : " + LivreDB.findById(nouveauLivre.getId()));

            // ── Exemplaires ──
            sousSection("M1.3 : Ajout d'un exemplaire du livre id=1 dans l'annexe id=1");
            Exemplaire nouvelExemplaire = new Exemplaire(EnumEtatLivre.DISPONIBLE, 1, 1);
            ExemplaireDB.save(nouvelExemplaire);
            System.out.println("Exemplaire ajouté : " + nouvelExemplaire);

            sousSection("M1.3 : Exemplaires du livre id=1");
            ExemplaireDB.findByLivre(1).forEach(System.out::println);

            sousSection("M1.3 : Exemplaires DISPONIBLES du livre id=1");
            ExemplaireDB.findDisponible(1).forEach(System.out::println);

            sousSection("M1.3 : setEtat() : passage à EMPRUNTE");
            ExemplaireDB.setEtat(nouvelExemplaire.getId(), EnumEtatLivre.EMPRUNTE);

            sousSection("M1.3 : updateAnnexe() : déplacement vers annexe id=2");
            ExemplaireDB.updateAnnexe(nouvelExemplaire.getId(), 2);

            sousSection("M1.3 : Nombre total d'exemplaires du livre id=1");
            System.out.println("Nombre : " + ExemplaireDB.countByLivre(1));

            // Remise à l'état initial pour les tests suivants
            ExemplaireDB.setEtat(nouvelExemplaire.getId(), EnumEtatLivre.DISPONIBLE);
            ExemplaireDB.updateAnnexe(nouvelExemplaire.getId(), 1);


            
            // MODULE M2 : MEMBRES & EMPRUNTS
            // Membre · Emprunt
            section("MODULE M2 : MEMBRES & EMPRUNTS");

            // ── Membres ──
            sousSection("M2.1 : Ajout d'un nouveau membre");
            Membre nouveauMembre = new Membre(0, "Niang", "Omar");
            MembreDB.save(nouveauMembre);
            System.out.println("Membre ajouté : " + nouveauMembre);

            sousSection("M2.1 : Lecture du membre id=2 (Ibrahima Fall, solde > 0)");
            Membre membreAvecSolde = MembreDB.findById(2);
            System.out.println(membreAvecSolde);

            sousSection("M2.1 : peutEmprunter() pour le membre avec solde > 0");
            System.out.println("Peut emprunter ? " + membreAvecSolde.peutEmprunter());
            // Attendu : false (solde_amendes = 500 FCFA)

            sousSection("M2.1 : peutEmprunter() pour le membre id=1 (Aminata, solde = 0)");
            Membre membreSansAmende = MembreDB.findById(1);
            System.out.println("Peut emprunter ? " + membreSansAmende.peutEmprunter());
            // Attendu : true

            sousSection("M2.1 : updateSoldeAmendes()");
            MembreDB.updateSoldeAmendes(nouveauMembre.getId(), 0.0);
            System.out.println("Solde mis à jour pour le membre id=" + nouveauMembre.getId());

            sousSection("M2.1 : Modification du membre ajouté");
            nouveauMembre.setNom("Niang-Diallo");
            MembreDB.update(nouveauMembre);
            System.out.println("Nom mis à jour : " + MembreDB.findById(nouveauMembre.getId()));

            // ── Emprunts ──
            sousSection("M2.2 : Création d'un emprunt valide (membre id=1, exemplaire ajouté)");
            Emprunt nouvelEmprunt = new Emprunt(0, membreSansAmende.getId(), nouvelExemplaire.getId());
            EmpruntDB.save(nouvelEmprunt);
            ExemplaireDB.setEtat(nouvelExemplaire.getId(), EnumEtatLivre.EMPRUNTE);
            System.out.println("Emprunt créé : " + nouvelEmprunt);

            sousSection("M2.2 : Tentative d'emprunt pour membre avec solde > 0 (doit échouer)");
            try {
                Emprunt empruntBloque = new Emprunt(0, membreAvecSolde.getId(), 7);
                EmpruntDB.save(empruntBloque);
            } catch (Exception e) {
                System.out.println("Emprunt bloqué (attendu) : " + e.getMessage());
            }

            sousSection("M2.2 : Emprunts du membre id=1");
            EmpruntDB.findByMembre(membreSansAmende.getId()).forEach(System.out::println);

            sousSection("M2.2 : Tous les emprunts EN_COURS");
            EmpruntDB.findEnCours().forEach(System.out::println);

            sousSection("M2.2 : estEnRetard() sur l'emprunt id=1 (date passée en base)");
            Emprunt empruntEnRetard = EmpruntDB.findById(1);
            System.out.println("En retard ? " + empruntEnRetard.estEnRetard());
            System.out.println("Jours de retard : " + empruntEnRetard.calculerJoursRetard());

            sousSection("M2.2 : Retour de l'exemplaire , exemplaire repasse à DISPONIBLE");
            nouvelEmprunt.retour(LocalDate.now());
            EmpruntDB.retourner(nouvelEmprunt.getId(), new Date());
            ExemplaireDB.setEtat(nouvelExemplaire.getId(), EnumEtatLivre.DISPONIBLE);
            System.out.println("Retour enregistré. Exemplaire repassé à DISPONIBLE.");


            
            // MODULE M3 : AMENDES & CAISSE
            // Amende · Caisse · Transaction
            
            section("MODULE M3 : AMENDES & CAISSE");

            // ── Génération d'amende ───
            sousSection("M3.1 : Génération d'une amende pour l'emprunt id=1 (en retard)");
            int joursRetard = empruntEnRetard.calculerJoursRetard();
            System.out.println("Jours de retard : " + joursRetard);
            if (joursRetard > 0) {
                GestionAmendes.genererAmende(empruntEnRetard.getId(), joursRetard);
            } else {
                // Simulation : on force 5 jours pour que le test puisse tourner
                System.out.println("(Simulation : génération avec 5 jours forcés)");
                GestionAmendes.genererAmende(empruntEnRetard.getId(), 5);
            }

            sousSection("M3.1 : Génération avec 0 jours (doit lever IllegalArgumentException)");
            try {
                GestionAmendes.genererAmende(1, 0);
            } catch (IllegalArgumentException e) {
                System.out.println("Exception attendue : " + e.getMessage());
            }

            sousSection("M3.1 : Vérification de l'amende liée à l'emprunt id=1");
            System.out.println(AmendeDB.findByEmprunt(empruntEnRetard.getId()));

            // ── Paiement d'amende ──
            sousSection("M3.2 : Paiement de l'amende id=2 (NON_PAYEE)");
            System.out.println("Solde caisse avant : " + CaisseDB.getSolde(1) + " FCFA");
            GestionAmendes.payerAmende(2, 1);
            System.out.println("Solde caisse après : " + CaisseDB.getSolde(1) + " FCFA");

            sousSection("M3.2 : Paiement de l'amende id=2 déjà PAYEE (doit échouer + rollback)");
            try {
                GestionAmendes.payerAmende(2, 1);
            } catch (Exception e) {
                System.out.println("Erreur attendue : " + e.getMessage());
            }

            sousSection("M3.2 : Paiement avec amendeId invalide (doit échouer + rollback)");
            try {
                GestionAmendes.payerAmende(999, 1);
            } catch (Exception e) {
                System.out.println("Erreur attendue : " + e.getMessage());
            }

            // ── Affichages ──
            sousSection("M3.3 : Toutes les amendes");
            AmendeDB.afficherAmendes(AmendeDB.findAll());

            sousSection("M3.3 : Amendes NON_PAYEE uniquement");
            AmendeDB.afficherAmendes(AmendeDB.findNonPayees());

            sousSection("M3.3 : Historique complet des transactions");
            CaisseDB.afficherHistorique();

            sousSection("M3.3 : Transactions de type AMENDE uniquement");
            TransactionDB.findByType(EnumTypeTransaction.AMENDE).forEach(System.out::println);


            
            // MODULE M4 : ANNEXES & LIVRAISONS
            // Annexe · Vehicule · Livraison · LivraisonExemplaire
        
            section("MODULE M4 : ANNEXES & LIVRAISONS");

            // ── Annexes et véhicules ──
            sousSection("M4.1 : Liste de toutes les annexes");
            AnnexeDB.findAll().forEach(System.out::println);

            sousSection("M4.1 : Annexe id=1");
            System.out.println(AnnexeDB.findById(1));

            sousSection("M4.1 : Exemplaires disponibles dans l'annexe id=1");
            System.out.println("Disponibles : " + AnnexeDB.getExemplairesDisponibles(1));

            sousSection("M4.1 : Liste de tous les véhicules");
            VehiculeDB.findAll().forEach(System.out::println);

            sousSection("M4.1 : Véhicules disponibles uniquement");
            VehiculeDB.findDisponibles().forEach(System.out::println);

            sousSection("M4.1 : Changer l'état du véhicule id=3 → INDISPONIBLE");
            VehiculeDB.setEtat(3, EnumEtatVoiture.INDISPONIBLE);
            System.out.println("Véhicule id=3 mis à INDISPONIBLE.");

            sousSection("M4.1 : Remettre le véhicule id=3 à DISPONIBLE");
            VehiculeDB.setEtat(3, EnumEtatVoiture.DISPONIBLE);

            // ── Livraisons ──
            sousSection("M4.2 : Création d'une livraison (véhicule=1, départ=1, arrivée=3)");
            Livraison nouvelleLivraison = new Livraison(1, 1, 3, LocalDate.now());
            LivraisonDB.save(nouvelleLivraison);
            System.out.println("Livraison créée, id : " + nouvelleLivraison.getId());

            sousSection("M4.2 : Démarrer la livraison");
            LivraisonDB.demarrer(nouvelleLivraison.getId());
            System.out.println("Livraison démarrée.");

            sousSection("M4.2 : Ajouter l'exemplaire id=4 à la livraison");
            LivraisonExemplaire le1 = new LivraisonExemplaire(nouvelleLivraison.getId(), 4);
            LivraisonExemplaireDB.ajouterExemplaire(le1);

            sousSection("M4.2 : Ajouter l'exemplaire id=5 à la livraison");
            LivraisonExemplaire le2 = new LivraisonExemplaire(nouvelleLivraison.getId(), 5);
            LivraisonExemplaireDB.ajouterExemplaire(le2);

            sousSection("M4.2 : Marquer l'exemplaire id=4 reçu en BON état");
            LivraisonExemplaireDB.marquerRecu(nouvelleLivraison.getId(), 4);
            System.out.println("Exemplaire id=4 : BON.");

            sousSection("M4.2 : Marquer l'exemplaire id=5 ENDOMMAGE");
            LivraisonExemplaireDB.marquerEndommage(nouvelleLivraison.getId(), 5);
            // L'exemplaire reçu endommagé passe à ENDOMMAGE en base
            ExemplaireDB.setEtat(5, EnumEtatLivre.ENDOMMAGE);
            System.out.println("Exemplaire id=5 : ENDOMMAGE.");

            sousSection("M4.2 : Finaliser la livraison, déplacer les exemplaires vers annexe id=3");
            LivraisonDB.finaliser(nouvelleLivraison.getId());
            // Mise à jour de l'annexe de chaque exemplaire transporté (M1→M4)
            ExemplaireDB.updateAnnexe(4, 3);
            ExemplaireDB.updateAnnexe(5, 3);
            System.out.println("Livraison finalisée. Exemplaires déplacés vers annexe id=3.");

            sousSection("M4.2 : Livraisons du véhicule id=1");
            LivraisonDB.findByVehicule(1).forEach(System.out::println);


            // MODULE M5 : CONSERVATION
            // CapteurEnvironnement · AlerteConservation
            
            section("MODULE M5 : CONSERVATION");

            // ── Capteurs ──
            sousSection("M5.1 : Liste de tous les capteurs");
            List<CapteurEnvironnement> capteurs = CapteurDB.findAll();
            capteurs.forEach(System.out::println);

            sousSection("M5.1 : Capteurs de l'annexe id=1");
            CapteurDB.findByAnnexe(1).forEach(System.out::println);

            sousSection("M5.1 : Simulation d'une mesure hors limite sur le capteur id=1");
            CapteurEnvironnement capteur = capteurs.get(0);
            double ancienneValeur = capteur.getValeurActuelle();
            capteur.mesurer(capteur.getSeuilMax() + 5.0);
            CapteurDB.updateValeur(capteur.getId(), capteur.getValeurActuelle());
            System.out.println("Valeur simulée : " + capteur.getValeurActuelle());
            System.out.println("Hors limite ? " + capteur.estHorsLimite());
            System.out.println("Type d'alerte : " + capteur.getTypeAlerte());

            sousSection("M5.1 : Capteurs actuellement hors limites");
            CapteurDB.findHorsLimite().forEach(System.out::println);

            // ── Alertes ──
            sousSection("M5.2 : Boucle de surveillance, génération automatique des alertes");
            // Pour chaque capteur hors limite → on crée une alerte en base
            for (CapteurEnvironnement c : CapteurDB.findAll()) {
                if (c.estHorsLimite()) {
                    AlerteConservation alerte = new AlerteConservation(
                        c.getId(), c.getValeurActuelle(), c.getTypeAlerte()
                    );
                    AlerteDB.save(alerte);
                    System.out.println("Alerte générée : " + alerte);
                }
            }

            sousSection("M5.2 — Toutes les alertes");
            AlerteDB.findAll().forEach(System.out::println);

            sousSection("M5.2 — Alertes non traitées");
            List<AlerteConservation> alertesNT = AlerteDB.findNonTraitees();
            alertesNT.forEach(System.out::println);

            sousSection("M5.2 — Traitement de toutes les alertes non traitées");
            for (AlerteConservation alerte : alertesNT) {
                AlerteDB.traiter(alerte.getId());
                alerte.traiter();
                System.out.println("Traitée : " + alerte);
            }

            // Remise à la valeur initiale du capteur
            capteur.mesurer(ancienneValeur);
            CapteurDB.updateValeur(capteur.getId(), ancienneValeur);


            
            // ÉTAT FINAL : Résumé complet du système
            
            section("ETAT FINAL DU SYSTÈME");

            sousSection("Emprunts EN_COURS");
            List<Emprunt> empruntsEnCours = EmpruntDB.findEnCours();
            if (empruntsEnCours.isEmpty()) {
                System.out.println("Aucun emprunt en cours.");
            } else {
                empruntsEnCours.forEach(System.out::println);
            }

            sousSection("Amendes NON_PAYEE restantes");
            AmendeDB.afficherAmendes(AmendeDB.findNonPayees());

            sousSection("Solde final de la caisse");
            System.out.println("Solde : " + CaisseDB.getSolde(1) + " FCFA");

            sousSection("Alertes non traitées restantes");
            List<AlerteConservation> alertesRestantes = AlerteDB.findNonTraitees();
            if (alertesRestantes.isEmpty()) {
                System.out.println("Aucune alerte en attente.");
            } else {
                alertesRestantes.forEach(System.out::println);
            }

            sousSection("Capteurs hors limite en fin de scénario");
            List<CapteurEnvironnement> capteursHL = CapteurDB.findHorsLimite();
            if (capteursHL.isEmpty()) {
                System.out.println("Tous les capteurs sont dans les limites.");
            } else {
                capteursHL.forEach(System.out::println);
            }

            System.out.println("\n" + "=".repeat(60));
            System.out.println("  Scénario terminé avec succès.");
            System.out.println("=".repeat(60));

        } catch (Exception e) {
            System.out.println("\nErreur inattendue : " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Fermeture propre de la connexion
            DatabaseConnection.close();
        }
    }
}