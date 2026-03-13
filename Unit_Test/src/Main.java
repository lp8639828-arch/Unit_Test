import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/TEST";
        String username = "root";
        String password = "root";


        try {
            // 1. Connect to MySQL
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to Database!");




            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


