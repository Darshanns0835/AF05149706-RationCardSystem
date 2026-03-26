package Rationcard;

import java.sql.*;

public class DBConnection {

    static Connection getConnection() throws SQLException {
        String url  = "jdbc:mysql://localhost:3306/ration_db";
        String user = "root";
        String pass = "Darshu@1203!";
        return DriverManager.getConnection(url, user, pass);
    }
}