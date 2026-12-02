package Day 8;
import java.sql.*;

class DBConnection {
    static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/company_db",
            "root",
            "password"
        );
    }
}

