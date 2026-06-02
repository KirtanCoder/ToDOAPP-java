package util;

import java.sql.Connection;
import java.sql.DriverManager;

// DBConnection class - database se connection banane ke liye
// JDBC driver use kar ke MySQL database ko connect karte hain
public class DBConnection {

    // Database URL - localhost par database kaun sa aur port kaun sa
    private static final String URL =
            "jdbc:mysql://localhost:3306/todo_db";

    // Database username
    private static final String USER = "root";

    // Database password
    private static final String PASSWORD = "root";

    // Static method jo database connection return karta hai
    // Isko koi bhi file se call kar sakte hain
    public static Connection getConnection() {

        try {

            // MySQL JDBC driver load karte hain
            Class.forName("com.mysql.cj.jdbc.Driver");

            // URL, username aur password ke saath database se connect karte hain
            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

        } catch (Exception e) {

            // Agar error aa to error print karte hain
            e.printStackTrace();
        }

        // Agar connection fail ho to null return karte hain
        return null;
    }
}