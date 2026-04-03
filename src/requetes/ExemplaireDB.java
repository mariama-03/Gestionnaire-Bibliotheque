package requetes;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import config.DatabaseConnection;
import models.Exemplaire;
import enums.EnumEtatlivre;


public class ExemplaireDB {

    public static void save(Exemplaire exemplaire) throws SQLException{
        String sql = "INSERT INTO Exemplaire (etat, idlivre, annexeid) VALUES (?, ?, ?)";

        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        stmt.setString(1, exemplaire.getEtat().name());
        stmt.setInt(2, exemplaire.getIdLivre());
        stmt.setInt(3, exemplaire.getAnnexeid());

        stmt.executeUpdate();

        ResultSet Keys = stmt.getGeneratedKeys();

        if(Keys.next()){
            int idgenere = Keys.getInt(1);
            exemplaire.setId(idgenere);
        }

        stmt.close();

        System.out.println("Exemplaire enregistré avec succès!");
    }

    public static List<Exemplaire> findByLivre(int idlivre) throws SQLException{
        String sql = "SELECT * FROM Exemplaire WHERE idLivre = ?";

        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
        stmt.setInt(1, idlivre);

        ResultSet rs = stmt.executeQuery();

        List<Exemplaire> liste =new ArrayList<>();

        while(rs.next()){
            int idex= rs.getInt("id");
            EnumEtatlivre etatex = EnumEtatlivre.valueOf(rs.getString("etat"));
            int annexeidex = rs.getInt("annexeid");
            int idlivreex = rs.getInt("idLivre");

            liste.add(new Exemplaire (idex, etatex, idlivreex, annexeidex));
        }
        return liste;
    }

    public static List<Exemplaire> findDisponible(int idLivre) throws SQLException{
        String sql = "SELECT * FROM Exemplaire WHERE idLivre = ? AND etat = 'DIPONIBLE'";

        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);

        stmt.setInt(1, idLivre);

        ResultSet rs = stmt.executeQuery();

        List<Exemplaire> liste = new ArrayList<>();

        while(rs.next()){
            int idex = rs.getInt("id");
            EnumEtatlivre etatex = EnumEtatlivre.valueOf(rs.getString("etat"));
            int annexeidex = rs.getInt("annexeid");
            int idLivreex = rs.getInt("idLivre");

            liste.add(new Exemplaire (idex, etatex,idLivreex, annexeidex));
        }
        return liste;
    }

    public static int countByLivre(int idlivre) throws SQLException {
 
        String sql = "SELECT COUNT(*) FROM Exemplaire WHERE livre_id = ?";
 
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);
        stmt.setInt(1, idlivre);
 
        ResultSet rs = stmt.executeQuery();
        int total = 0;
        if (rs.next()) {
            total = rs.getInt(1);
        }
 
        stmt.close();
        return total;
    }
 

    public static void setEtat(int idexemplaire, EnumEtatlivre nouveletat) throws SQLException{
        String sql = "UPDATE Exemplaire SET etat = ? WHERE id = ?";
         
        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);

        stmt.setString(1, nouveletat.name());
        stmt.setInt(2, idexemplaire);
        stmt.executeUpdate();
        stmt.close();

        System.out.println("Etat de l'exemplaire mis à jour avec succès!");
    }

    public static void updateAnnexe(int idexemplaire, int annexeid) throws SQLException{
        String sql = "UPDATE Exemplaire SET annexeid = ? WHERE id = ?";

        PreparedStatement stmt = DatabaseConnection.getInstance().prepareStatement(sql);

        stmt.setInt(1, annexeid);
        stmt.setInt(2, idexemplaire);

        stmt.executeUpdate();
        stmt.close();
    }
}
