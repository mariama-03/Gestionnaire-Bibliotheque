package requetes;

import config.DatabaseConnection;
import enums.EnumTypeTransaction;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import models.Transaction;


public class TransactionDB {
    public static void save(Transaction transaction) throws SQLException{
        String requete = "INSERT INTO transaction (caisse_id, motif_id, montant, date, type, description) VALUES (?, ?, ?, ?, ?::enum_type_transaction, ?)";
    
        Connection connection = DatabaseConnection.getInstance();
        PreparedStatement stmt = connection.prepareStatement(requete, Statement.RETURN_GENERATED_KEYS);

        stmt.setInt(1, transaction.getCaisseId());
        if(transaction.getMotifId() != null){
            stmt.setInt(2, transaction.getMotifId());
        }
        else{
            stmt.setNull(2, Types.INTEGER);
        }
        stmt.setDouble(3, transaction.getMontant());
        stmt.setDate(4, Date.valueOf(transaction.getDate()));
        stmt.setString(5, transaction.getType().name());
        stmt.setString(6, transaction.getDescription());

        stmt.executeUpdate();

        ResultSet ids = stmt.getGeneratedKeys();
        if (ids.next()) {
            transaction.setId(ids.getInt(1));
        }
        ids.close();

        stmt.close();    
    }

    public static List<Transaction> findAll() throws SQLException {
        String sql = "SELECT * FROM transaction ORDER BY date DESC";
 
        Connection connection = DatabaseConnection.getInstance();
        Statement stmt = connection.createStatement();
        ResultSet res = stmt.executeQuery(sql);
 
        List<Transaction> transactions = new ArrayList<>();
        while (res.next()) {
            transactions.add(construireTransaction(res));
        }
 
        res.close();
        stmt.close();
        return transactions;
    }

    public static List<Transaction> findByType(EnumTypeTransaction type) throws SQLException {
        String requete = "SELECT * FROM transaction WHERE type = ?::enum_type_transaction ORDER BY date DESC";
 
        Connection connexion = DatabaseConnection.getInstance();
        PreparedStatement stmt = connexion.prepareStatement(requete);

        stmt.setString(1, type.name());
 
        ResultSet res = stmt.executeQuery();
        List<Transaction> transactions = new ArrayList<>();
 
        while (res.next()) {
            transactions.add(construireTransaction(res));
        }
 
        res.close();
        stmt.close();
        return transactions;
    }

    public static void afficherHistorique() throws SQLException {
        List<Transaction> transactions = findAll();
 
        System.out.println("\t\t=== Historique des transactions ===");
        System.out.printf("%-5s %-15s %-12s %-12s %-8s %s%n", "ID", "TYPE", "MONTANT", "DATE", "MOTIF", "DESCRIPTION");
        System.out.println("-".repeat(90));
 
        for (Transaction t : transactions) {
            System.out.printf("%-5d %-15s %-12.2f %-12s %-8s %s%n",
                t.getId(),
                t.getType(),
                t.getMontant(),
                t.getDate(),
                t.getMotifId() != null ? t.getMotifId() : "--",
                t.getDescription()
            );
        }
 
        System.out.println("-".repeat(90));
        System.out.println("Total : " + transactions.size() + " transaction(s)");
    }

    private static Transaction construireTransaction(ResultSet res) throws SQLException {
        // motif_id peut être NULL en base donc on récupère Integer (pas int)
        int motifIdRaw = res.getInt("motif_id");
        Integer motifId = res.wasNull() ? null : motifIdRaw;
 
        return new Transaction(
            res.getInt("id"),
            res.getInt("caisse_id"),
            motifId,
            res.getDouble("montant"),
            res.getDate("date").toLocalDate(),
            EnumTypeTransaction.valueOf(res.getString("type")),
            res.getString("description")
        );
    }
}
