package fraud;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/fraud_db?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "shiva123"; // change if needed

            return DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            System.out.println("DB Error: " + e.getMessage());
            return null;
        }
    }
}