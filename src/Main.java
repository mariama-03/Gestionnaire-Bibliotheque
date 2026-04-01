import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;
public class Main {
    
    public static void main(String[] args){
        try {    
            Connection connection = DatabaseConnection.getInstance();
        } 
        catch (SQLException e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
        }finally {
            DatabaseConnection.close();
        }
        
    }

}
