import config.DatabaseConnection;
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

        } 
        
        catch (Exception e) {
            System.out.println("Attention : " + e.getMessage());
        }
        finally {
            DatabaseConnection.close();
        }
        
    }

}
