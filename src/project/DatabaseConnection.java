package project;

import java.sql.*;

public class DatabaseConnection {
    private static final String URL = System.getenv("GARAGE_DB_URL");
    private static final String USERNAME = System.getenv("GARAGE_DB_USERNAME");
    private static final String PASSWORD = System.getenv("GARAGE_DB_PASSWORD");

    // Get database connection
    public Connection getConnection() throws SQLException {
        if (URL == null || USERNAME == null || PASSWORD == null) throw new SQLException("Set GARAGE_DB_URL, GARAGE_DB_USERNAME and GARAGE_DB_PASSWORD first.");
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    // Check if customer exists with given ID and email
    public boolean checkCustomer(int customerId, String email) throws SQLException {
        String query = "SELECT COUNT(*) FROM Tbl_Customers WHERE CustomerID = ? AND Email = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, customerId);
            stmt.setString(2, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            return false;
        }
    }
}