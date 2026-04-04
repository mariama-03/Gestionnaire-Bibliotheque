import config.DatabaseConnection;
import java.sql.SQLException;
import java.util.List;
import models.*;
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
                List <Exemplaire> exemplairesDispo = ExemplaireDB.findDisponible(14);
                for(Exemplaire ex : exemplairesDispo){
                    System.out.println(ex);
                }

                // Changer l'état
                // ExemplaireDB.setEtat(28, EnumEtatLivre.EMPRUNTE);

                // Changer l'annexe
                ExemplaireDB.updateAnnexe(28, 3);

                // Compter par livre
                System.out.println(ExemplaireDB.countByLivre(14));


        } 
        
        catch (SQLException e) {
            System.out.println("Attention : " + e.getMessage());
        }finally {
            DatabaseConnection.close();
        }
        
    }

}
