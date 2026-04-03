package requetes;
import java.sql.*;

import config.DatabaseConnection;
import models.Exemplaire;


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
}
