package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnection {

    private static final String URL      = "jdbc:postgresql://localhost:5433/bibliotheque";
    private static final String USER     = "bibliotheque_user";
    private static final String PASSWORD = "biblio1234";

    private static Connection instance = null;

    
    private DatabaseConnection() {}

    public static Connection getInstance() throws SQLException {
        if (instance == null || instance.isClosed()) {
            instance = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion à la base de données établie.");
        }
        return instance;
    }

    // Méthode pour fermer la connexion
    public static void close() {
        if (instance != null) {
            try {
                instance.close();
                System.out.println("Connexion fermée.");
            } catch (SQLException e) {
                System.out.println("Erreur lors de la fermeture : " + e.getMessage());
            }
        }
    }
}