import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;


public class InsertRecord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        try {
            // Step 1: Establish connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/TEST",
                    "root",
                    "root"
            );


            // Step 2: SQL query
            String query = "INSERT INTO employee (name,department, salary) VALUES (?, ?, ?)";


            // Step 3: PreparedStatement
            PreparedStatement ps = con.prepareStatement(query);


            // Step 4: Accept input
            System.out.print("Enter Name: ");
            String name = sc.nextLine();


            System.out.print("Enter department: ");
            String department = sc.nextLine();


            System.out.print("Enter salary: ");
            int salary = sc.nextInt();


            // Step 5: Bind values
            ps.setString(1, name);
            ps.setString(2, department);
            ps.setInt(3, salary);


            // Step 6: Execute query
            int rows = ps.executeUpdate();
            System.out.println(rows + " record inserted successfully!");


            // Step 7: Close connection
            con.close();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
