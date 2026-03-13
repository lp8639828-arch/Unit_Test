import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


public class SelectRecord {
    public static void main(String[] args) {


        try {
            // Step 1: Establish connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/TEST",
                    "root",
                    "root"
            );


            // Step 2: SQL query
            String query = "SELECT * FROM employee";


            // Step 3: Statement
            Statement st = con.createStatement();


            // Step 4: Execute query
            ResultSet rs = st.executeQuery(query);


            // Step 5: Process records
            System.out.println("\n--- Employee Records ---");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("department") + " | " +
                                rs.getInt("salary")
                );
            }


            // Step 6: Close connection
            con.close();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
