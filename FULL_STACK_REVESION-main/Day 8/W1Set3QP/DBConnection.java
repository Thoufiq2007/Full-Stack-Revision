package Day 8.W1Set3QP;

import java.sql.*;

class DBConnection {
    static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/store_db",
            "root",
            "password"
        );
    }
}