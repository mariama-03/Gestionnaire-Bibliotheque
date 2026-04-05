package requetes;

import config.DatabaseConnection;
import enums.EnumStatutAmende;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import models.Amende;


public class AmendeDB {
    public static void save(Amende amende) throws SQLException{
        String requete = "INSERT INTO amende (emprunt_id, date_emission, montant, statut) VALUES (?,?,?,?::enum_statut_amende)";

        Connection connection = DatabaseConnection.getInstance();
        PreparedStatement stmt = connection.prepareStatement(requete, Statement.RETURN_GENERATED_KEYS);

        stmt.setInt(1, amende.getEmpruntId());
        stmt.setDate(2, Date.valueOf(amende.getDateEmission()));
        stmt.setDouble(3, amende.getMontant());
        stmt.setString(4, amende.getStatut().name());

        stmt.executeUpdate();

        // Récupérer l'id généré par postgres et l'affecter à l'objet
        ResultSet ids = stmt.getGeneratedKeys();
        if (ids.next()) {
            amende.setId(ids.getInt(1));
        }
        ids.close();

        stmt.close();
        System.out.println("Amende enregistree avec succès!");
    }

    public static Amende findById(int id) throws SQLException{
        String requete = "SELECT * FROM amende WHERE id = ?";

        Connection connection = DatabaseConnection.getInstance();
        PreparedStatement stmt = connection.prepareStatement(requete);

        stmt.setInt(1, id);

        ResultSet res = stmt.executeQuery();
        Amende amende = null;
        if(res.next()){
            amende = construireAmende(res);

        }
        res.close();
        stmt.close();
        return amende;
    }


    public static List<Amende> findAll()throws SQLException{
        String requete = "SELECT * FROM amende";

        Connection connection = DatabaseConnection.getInstance();
        Statement stmt = connection.createStatement();
        
        ResultSet res = stmt.executeQuery(requete);

        List <Amende> amendes = new ArrayList<>();
        while(res.next()){
            amendes.add(construireAmende(res));
        }
        res.close();
        stmt.close();
        return amendes;
    }

    public static List<Amende> findNonPayees()throws SQLException{
        String requete = "SELECT * FROM amende WHERE statut = 'NON_PAYEE'::enum_statut_amende ORDER BY date_emission";

        Connection connection = DatabaseConnection.getInstance();
        Statement stmt = connection.createStatement();
        
        ResultSet res = stmt.executeQuery(requete);

        List <Amende> amendes = new ArrayList<>();
        while(res.next()){
            amendes.add(construireAmende(res));
        }
        res.close();
        stmt.close();
        return amendes;
    
    }

    public static Amende findByEmprunt(int empruntId) throws SQLException{
        String requete = "SELECT * FROM amende WHERE emprunt_id = ?";

        Connection connection = DatabaseConnection.getInstance();
        PreparedStatement stmt = connection.prepareStatement(requete);

        stmt.setInt(1, empruntId);

        ResultSet res = stmt.executeQuery();
        Amende amende = null;
        if(res.next()){
            amende = construireAmende(res);

        }
        res.close();
        stmt.close();
        return amende;
    }

    public static void marquerPayee(int id)throws SQLException{
        String requete = "UPDATE amende SET statut = 'PAYEE'::enum_statut_amende WHERE id = ?";

        Connection connection = DatabaseConnection.getInstance();
        PreparedStatement stmt = connection.prepareStatement(requete);
        
        stmt.setInt(1, id);
        stmt.executeUpdate();

        stmt.close();

    } 
    
    public static void afficherAmendes(List<Amende> amendes) {
        String separateur = "+-----+---------+---------------+-------------+-----------+";
        String entete     = "| ID  | EMPRUNT | DATE EMISSION | MONTANT     | STATUT    |";

        System.out.println("=== Liste des amendes ===");
        System.out.println(separateur);
        System.out.println(entete);
        System.out.println(separateur);

        for (Amende a : amendes) {
            System.out.printf("| %-4d| %-8d| %-14s| %-12s| %-10s|%n",
                a.getId(),
                a.getEmpruntId(),
                a.getDateEmission(),
                a.getMontant() + " FCFA",
                a.getStatut()
            );
        }
        System.out.println(separateur);

        System.out.println("Total : " + amendes.size() + " amende(s)");
    }

    private static Amende construireAmende(ResultSet res) throws SQLException{
        return new Amende(  res.getInt("id"), 
                            res.getInt("emprunt_id"),
                            res.getDate("date_emission").toLocalDate(),
                            res.getDouble("montant"),
                            EnumStatutAmende.valueOf(res.getString("statut"))
                            );
    }
}
