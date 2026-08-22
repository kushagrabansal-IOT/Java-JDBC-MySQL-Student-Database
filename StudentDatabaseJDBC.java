import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcDemo {

    private static final String URL =
            "jdbc:mysql://localhost:3306/college";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {

        String insertSQL = "INSERT INTO student (id, name, branch) VALUES (?, ?, ?)";
        String selectSQL = "SELECT id, name, branch FROM student";

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to MySQL
            try (Connection con =
                         DriverManager.getConnection(URL, USER, PASSWORD)) {

                System.out.println("Connected to MySQL successfully.");

                // Insert student record
                try (PreparedStatement ps =
                             con.prepareStatement(insertSQL)) {

                    ps.setInt(1, 101);
                    ps.setString(2, "Rahul");
                    ps.setString(3, "CSE");

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Record Inserted");
                    }
                }

                // Retrieve student records
                try (Statement st = con.createStatement();
                     ResultSet rs = st.executeQuery(selectSQL)) {

                    System.out.println("\nStudent Records:");
                    System.out.println("-----------------------------");

                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String name = rs.getString("name");
                        String branch = rs.getString("branch");

                        System.out.println(
                                id + " " + name + " " + branch
                        );
                    }
                }
            }

        } catch (ClassNotFoundException e) {
            System.out.println(
                    "MySQL JDBC Driver not found. "
                    + "Add the Connector/J JAR to Referenced Libraries."
            );

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
