import java.sql.*;

public class DatabaseConnection {
    
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/wine_store",
                "root",
                ""  // Your MySQL password
            );
        } catch(Exception e) {
            System.out.println("Connection Failed: " + e);
        }
        return con;
    }
}