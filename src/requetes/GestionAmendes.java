package requetes;

import config.DatabaseConnection;
import enums.EnumTypeTransaction;
import java.sql.*;
import java.time.LocalDate;
import models.Amende;
import models.Caisse;
import models.Membre;
import models.Transaction;

public class GestionAmendes {
    public static Amende genererAmende(int empruntId, int joursRetard)throws SQLException{
        if(joursRetard <= 0){
            throw new IllegalArgumentException("Impossible de générer une amende : joursRetard doit être > 0. Reçu : " + joursRetard);
        }

        // Calcluer le montant
        double montant = Amende.calculerMontant(joursRetard);

        // Créer l'amende et la sauvegarder
        Amende amende = new Amende(empruntId, LocalDate.now(), montant);

        AmendeDB.save(amende);

        return amende;
    }


    public static void payerAmende(int amendeId, int caisseId) throws SQLException{
        Connection connection = DatabaseConnection.getInstance();

        connection.setAutoCommit(false);

        try {
            Amende amende = AmendeDB.findById(amendeId);

            if (amende == null) {
                throw new IllegalArgumentException(
                    "Amende introuvable avec l'id : " + amendeId
                );
            }
 
            if (amende.estPayee()) {
                throw new IllegalStateException(
                    "L'amende " + amendeId + " est déjà payée."
                );
            }
            // Marquer l'amende comme payée en base
            amende.payer();
            AmendeDB.marquerPayee(amendeId);

            // Créditer la caisse
            Caisse caisse = CaisseDB.getCaisse(caisseId);
            caisse.encaisser(amende.getMontant());
            CaisseDB.updateSolde(caisse);


            // Mettre a jour le solde d'amendes du membre
            Membre membre = MembreDB.findById(EmpruntDB.findById(amende.getEmpruntId()).getMembreId());
            if(membre == null){
                throw new IllegalStateException("Le membre associé à cette amende n'existe pas.");
            } 

            double nouveauSolde = membre.getSoldeAmendes() - amende.getMontant();

            MembreDB.updateSoldeAmendes(membre.getId(), nouveauSolde);


            //Créer et enregistrer la transaction 
            Transaction transaction = new Transaction(
                                                        caisse.getId(),
                                                        amende.getId(),
                                                        amende.getMontant(),
                                                        LocalDate.now(),
                                                        EnumTypeTransaction.AMENDE,
                                                        "Paiement amende #" + amendeId + " - " + membre.getPrenom() + " " + membre.getNom()
            );

            TransactionDB.save(transaction);

            connection.commit();

            System.out.println("Paiement enregistré avec succès.");
            System.out.println("Amende #" + amendeId + " : PAYEE");
            System.out.println("Caisse créditée de : " + amende.getMontant() + " FCFA");

        } catch (SQLException e) {
            connection.rollback();
            System.out.println("Erreur - Paiement annulé : " + e.getMessage());
            throw new SQLException("Echec du paiement. Annulation de toutes les modifications");
            // throw e;
        }
        finally{
            connection.setAutoCommit(true);
        }
    }
}
