import java.sql.*;

public class MySQLConnection {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/company_db";
        String user = "root";
        String password = "Yunar@100496";

        try {


            //  Connect to Database
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Database connected successfully!");

            // Create a Statement
            Statement stmt = con.createStatement();

            // Run Query
            ResultSet rs = stmt.executeQuery("SELECT * FROM employees");

            //  Display Result
            System.out.println("=== Employee List ===");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("name") + " - " + rs.getString("position"));
            }

            //  Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

