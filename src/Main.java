import config.DatabaseConnection;
import requetes.*;
public class Main {
    
    public static void main(String[] args){
        try {    
            // Connection connection = DatabaseConnection.getInstance();

        // Tests M1 Catalogue
            // 1.1 AuteurDB
                // Auteur auteur = new Auteur("Sow","Aminata","Sénégalaise","Test biographie");
                //Ajout d'un nouvel auteur
                // AuteurDB.save(auteur); 

                // Lire un auteur par id
                // System.out.println(AuteurDB.findById(1));

                // Lister tous les auteurs
                // List <Auteur> auteurs = AuteurDB.findAll();
                // for(Auteur a : auteurs){
                //     System.out.println(a);
                // }
                // Modifier un auteur
                // System.out.println(auteur.getId());
                // auteur.setBiographie("Biographie modifée");
                // AuteurDB.update(auteur);

                // Supprimer l'auteur ajouté
                // AuteurDB.delete(11);

            // 1.2 LivreDB
                // Ajouter un livre
                // Livre livre = new Livre("978-0-00-000001-0", "Livre de test", "roman", 2024);
                // LivreDB.save(livre);
                
                // Ajout d'un isbn dupliqué
                // LivreDB.save(livre);

                // Livre un livre par id
                // Livre livre  = LivreDB.findById(13);
                // System.out.println(livre);
                
                // Livres d'un auteur
                // System.out.println(LivreDB.findByAuteur(3));

                // Lister tous les livres
                // List <Livre> livres = LivreDB.findAll();
                // for(Livre l : livres){
                    // System.out.println(l);
                // }

                // Compter les exemplaires
                // System.out.println(livre.getNombreExemplaires());

                // Modifier un livre
                // livre.setGenre("nouvelles");
                // LivreDB.update(livre);

                // Supprimer le livre ajouté 
                // LivreDB.delete(livre.getId());

            // 1.3 ExemplaireDB
                // Ajouter un exemplaire
                // ExemplaireDB.save(new Exemplaire(EnumEtatLivre.DISPONIBLE, 14, 1));

                // Exemplaires d'un livre
                // List <Exemplaire> exemplaires = ExemplaireDB.findByLivre(14);
                // for(Exemplaire ex : exemplaires){
                //     System.out.println(ex);
                // }

                // Exemplaires DISPONIBLES
                // List <Exemplaire> exemplairesDispo = ExemplaireDB.findDisponible(14);
                // for(Exemplaire ex : exemplairesDispo){
                    // System.out.println(ex);
                // }

                // Changer l'état
                // ExemplaireDB.setEtat(28, EnumEtatLivre.EMPRUNTE);

                // Changer l'annexe
                // ExemplaireDB.updateAnnexe(28, 3);

                // Compter par livre
                // System.out.println(ExemplaireDB.countByLivre(14));



        // Tests de M2 Emprunts
            // 2.1 MembreDB
                // Ajouter un membre
                // MembreDB.save(new Membre(0, "Niang", "Omar"));

                // Lecture d'un membre par son id
                // Membre membre = MembreDB.findById(11);
                // System.out.println(membre);

                // Lister tous les membres
                // List <Membre> membres = MembreDB.findAll();
                // for(Membre m : membres){
                //     System.out.println(m);
                // }

                // Vérifier peut emprunter
                // System.out.println(membre.peutEmprunter());

                // Mettre à jour le solde 
                // MembreDB.updateSoldeAmendes(11, 5000.0);

                // Modifier le membre
                // membre.setNom("Asuna");
                // MembreDB.update(membre);


            // 2.2. EmpruntDB
                // Créer un emprunt valide
                // Emprunt emprunt = new Emprunt(11, 11, 27); 
                // EmpruntDB.save(emprunt);

                // Lister les emprunts d'un membre
                // List <Emprunt> emprunts = EmpruntDB.findByMembre(11);
                // for(Emprunt m : emprunts){
                    // System.out.println(m);
                // }


                // Emprunts en cours 
                // List <Emprunt> empruntsEnCours = EmpruntDB.findEnCours();
                // for(Emprunt m : empruntsEnCours){
                    // System.out.println(m);
                // }

                // Vérifier retard
                // System.out.println(emprunt.estEnRetard());

                // Calculer jours de retard
                // System.out.println(emprunt.calculerJoursRetard());

                // retourner un exemplaire 
                // emprunt.retour(LocalDate.now());
                // EmpruntDB.retourner(11, new Date());
                // ExemplaireDB.setEtat(emprunt.getExemplaireId(), EnumEtatLivre.DISPONIBLE);




        // Tests de M3 Amendes
            // 3.1 Génération d'amende
                // Générer une amende valide
                // GestionAmendes.genererAmende(12, 7);

                // Générer une amende avec 0 jours de reard
                // GestionAmendes.genererAmende(13, 0);

                // Vérification en base
                // System.out.println(AmendeDB.findByEmprunt(12));

            // 3.2 Paiement amende
                // Payerune amende non payee
                // GestionAmendes.payerAmende(5,  1);
                
                // Payer une amende deja payee
                // GestionAmendes.payerAmende(2,  1);
                
                // Payer avec amende Id invalide
                // GestionAmendes.payerAmende(999,  1);

                // Vérifier caisse
                // System.out.println(CaisseDB.getSolde(1));

                //  Vérifier solde membre
                // System.out.println(MembreDB.findById(11).getSoldeAmendes());


            // 3.3 Amende et transaction
                // Liste de toutes les amendes
                // AmendeDB.afficherAmendes(AmendeDB.findAll());
                
                // Liste amendes non payees
                // AmendeDB.afficherAmendes(AmendeDB.findNonPayees());

                // Chercher amende par emprunt
                // System.out.println(AmendeDB.findByEmprunt(2));

                // Historique des transactions
                // CaisseDB.afficherHistorique();

                // Filtre par type
                // System.out.println(TransactionDB.findByType(EnumTypeTransaction.AMENDE));


        
        // Tests DE M4
            // 4.1 AnnexeDB et VehiculeDB
                // Liste de toytes les annexes
                // System.out.println(AnnexeDB.findAll());

                // Lire une anexe par id
                // System.out.println(AnnexeDB.findById(1));

                // Exemplaires disponibles
                // System.out.println(AnnexeDB.getExemplairesDisponibles(1));

                // Liste de tous les véhicules
                // System.out.println(VehiculeDB.findAll());

                // Vehicules disponibles
                // System.out.println(VehiculeDB.findDisponibles());

                // Changer état véhicule
                // VehiculeDB.setEtat(1, EnumEtatVoiture.INDISPONIBLE);

            // 4.2 LivraisonDB et LivraisonExemplaireDB
                // Créer un livraison

                // LivraisonDB.save(new Livraison(1,2,3, LocalDate.now()));
                // démarrer une livraison
                // LivraisonDB.demarrer(5);

                // Dépasser la capacite
                // LivraisonExemplaire le = new LivraisonExemplaire(5,11);
                // LivraisonExemplaireDB.ajouterExemplaire(le);

                // LivraisonExemplaireDB.marquerRecu(5,11);
                
                // Marquer endomage
                // LivraisonExemplaireDB.marquerEndommage(5,11);

                // finaliser livraison
                // LivraisonDB.finaliser(5);
                // ExemplaireDB.updateAnnexe(11, 3);


                // Livraison par vehicule
                System.out.println(LivraisonDB.findByVehicule(1));



        // Tests de M5
            // 5.1 CapteurDB
                // Lister tous les capteurs
                // System.out.println("=== Capteurs en base ===");
                // List<CapteurEnvironnement> capteurs = CapteurDB.findAll();
                // for (CapteurEnvironnement c : capteurs) System.out.println("  " + c);

                
                // Capteurs d'une annexe
                //  System.out.println(CapteurDB.findByAnnexe(1));

                //  Simuler mesure hors limite
                // System.out.println("\n=== Simulation mesure hors limite ===");
                // CapteurEnvironnement capteur = capteurs.get(0);
                // capteur.mesurer(capteur.getSeuilMax() + 5.0);
                // CapteurDB.updateValeur(capteur.getId(), capteur.getValeurActuelle());
                // System.out.println("  Capteur mis à jour : " + capteur);
                
                // Détecter hors limite
                // System.out.println("  Hors limite ? " + capteur.estHorsLimite());
                
                // Obtenir type alerte
                // System.out.println("  Type d'alerte    : " + capteur.getTypeAlerte());

                // Liste capteurs hors limites
                // List<CapteurEnvironnement> capteursHL = CapteurDB.findHorsLimite();
                // for (CapteurEnvironnement c : capteursHL) System.out.println("  " + c);

                // Ajouter un capteur
                // CapteurDB.insert(2, "HUMIDITE", 2.1, 1.7, 4.3);

                // Supprimer un capteur
                // CapteurDB.delete(9);

            // 5.2 Alerte DB
                // Générer une alerte
                // AlerteDB.save(new AlerteConservation(10,    120, "HUMIDITE ELEVEE"));


                // Liste des alertes
                // List<AlerteConservation> alertes = AlerteDB.findAll();
                // for (AlerteConservation a : alertes) System.out.println("  " + a);

                // Aletres non traitées
                // List<AlerteConservation> alertesNT = AlerteDB.findNonTraitees();
                // for (AlerteConservation a : alertesNT) System.out.println("  " + a);

                // Traiter une alerte
                // AlerteConservation alerte = alertesNT.get(0);
                // AlerteDB.traiter(alerte.getId());
                // alerte.traiter();
                



        } 
        
        catch (Exception e) {
            System.out.println("Attention : " + e.getMessage());
        }
        finally {
            DatabaseConnection.close();
        }
        
    }

}
