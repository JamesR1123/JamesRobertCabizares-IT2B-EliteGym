package config;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Transactions {

    // ---------------- CREATE ----------------
   public boolean createTransaction(int memberId, int serviceId, String serviceName, double amount) {
    String sql = "INSERT INTO transactions(member_id, service_id, service_name, amount, status, transaction_date) " +
              "VALUES (?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";

    try (Connection conn = config.connectDB();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, memberId);
        pst.setInt(2, serviceId);
        pst.setString(3, serviceName);
        pst.setDouble(4, amount);
        pst.setString(5, "Pending");

        pst.executeUpdate();
        return true;

    } catch (SQLException e) {
        System.out.println("Error creating transaction: " + e.getMessage());
        return false;
    }
}
   
   // ---------------- TRAINER TRANSACTIONS ----------------
public void loadTrainerTransactions(int trainerId, JTable table) {
    // 1. Updated SQL to include payment_method and reference_number
    String sql = "SELECT t.transaction_id, " +
                 "m.U_firstname || ' ' || m.U_lastname AS member_name, " +
                 "t.service_name, t.amount, t.status, t.transaction_date, " +
                 "t.payment_method, t.reference_number " + // Added these two
                 "FROM transactions t " +
                 "JOIN gym_services gs ON t.service_id = gs.service_id " +
                 "JOIN tbl_accounts m ON t.member_id = m.U_id " +
                 "WHERE gs.trainer_id = ? " +
                 "ORDER BY t.transaction_date DESC";

    try (Connection conn = config.connectDB();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, trainerId);
        ResultSet rs = pst.executeQuery();

        // 2. Updated Table Model to include the new columns
        DefaultTableModel model = new DefaultTableModel(
            new String[]{"Transaction ID", "Member", "Service", "Amount", "Status", "Date", "Payment Method", "Reference Number"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        table.setModel(model);

        // 3. Populate rows including the new data
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("transaction_id"),      // Index 0
                rs.getString("member_name"),      // Index 1
                rs.getString("service_name"),     // Index 2
                rs.getDouble("amount"),           // Index 3
                rs.getString("status"),           // Index 4
                rs.getString("transaction_date"), // Index 5
                rs.getString("payment_method"),   // Index 6
                rs.getString("reference_number")  // Index 7
            });
        }

    } catch (SQLException e) {
        System.out.println("Error loading trainer transactions: " + e.getMessage());
    }
}


    // ---------------- READ ----------------
    // Load only transactions for the logged-in user
   // ---------------- LOAD FOR MEMBER ----------------
    public void loadMyTransactions(int memberId, JTable table) {
        String sql = "SELECT t.transaction_id, " +
                     "COALESCE(a.U_firstname || ' ' || a.U_lastname, 'No Trainer') AS trainer_name, " +
                     "t.service_name, t.amount, t.status, t.transaction_date " +
                     "FROM transactions t " +
                     "LEFT JOIN gym_services gs ON t.service_id = gs.service_id " +
                     "LEFT JOIN tbl_accounts a ON gs.trainer_id = a.U_id " +
                     "WHERE t.member_id = ? " +
                     "ORDER BY t.transaction_date DESC";

        try (Connection conn = config.connectDB();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, memberId);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Trainer", "Service", "Amount", "Status", "Date"}, 0
            ) {
                @Override
                public boolean isCellEditable(int row, int column) { return false; }
            };
            
            table.setModel(model);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("transaction_id"),
                    rs.getString("trainer_name"),
                    rs.getString("service_name"),
                    String.format("%.2f", rs.getDouble("amount")),
                    rs.getString("status"),
                    rs.getString("transaction_date")
                });
            }
          

            

        } catch (SQLException e) {
            System.out.println("Error loading member transactions: " + e.getMessage());
        }
    }



    // ---------------- UPDATE ----------------
    // Only update the amount or status if needed, NOT service_name
    public boolean updateTransactionAmount(int transactionId, int memberId, double newAmount) {
    String sql = "UPDATE transactions SET amount=? WHERE transaction_id=? AND member_id=?";

    try (Connection conn = config.connectDB();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setDouble(1, newAmount);
        pst.setInt(2, transactionId);
        pst.setInt(3, memberId);

        int updated = pst.executeUpdate();
        return updated > 0;

    } catch (SQLException e) {
        System.out.println("Error updating transaction: " + e.getMessage());
        return false;
    }
}

    // Optionally update status (e.g., admin approves transaction)
    public boolean updateTransactionStatus(int transactionId, String newStatus) {
    String updateTxSql = "UPDATE transactions SET status=? WHERE transaction_id=?";
    // This subquery finds the service_id associated with this specific transaction
    String deactivateServiceSql = "UPDATE gym_services SET status = 'Inactive' " +
                                  "WHERE service_id = (SELECT service_id FROM transactions WHERE transaction_id = ?)";

    Connection conn = null;
    try {
        conn = config.connectDB();
        conn.setAutoCommit(false); // Start manual transaction

        // 1. Update the Transaction status
        try (PreparedStatement pstTx = conn.prepareStatement(updateTxSql)) {
            pstTx.setString(1, newStatus);
            pstTx.setInt(2, transactionId);
            pstTx.executeUpdate();
        }

        // 2. If status is 'Approved', deactivate the service automatically
        if (newStatus.equalsIgnoreCase("Approved")) {
            try (PreparedStatement pstSvc = conn.prepareStatement(deactivateServiceSql)) {
                pstSvc.setInt(1, transactionId);
                pstSvc.executeUpdate();
            }
        }

        conn.commit(); // Save changes to both tables
        return true;

    } catch (SQLException e) {
        if (conn != null) {
            try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
        }
        System.out.println("Error updating transaction status: " + e.getMessage());
        return false;
    } finally {
        if (conn != null) {
            try { conn.setAutoCommit(true); conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}

    // ---------------- DELETE ----------------
    // Only delete transactions for the logged-in user
    public boolean deleteTransaction(int transactionId, int memberId) {
    String sql = "DELETE FROM transactions WHERE transaction_id=? AND member_id=? AND status='Pending'";

    try (Connection conn = config.connectDB();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, transactionId);
        pst.setInt(2, memberId);

        int deleted = pst.executeUpdate();
        return deleted > 0;

    } catch (SQLException e) {
        System.out.println("Error deleting transaction: " + e.getMessage());
        return false;
    }
}
}
