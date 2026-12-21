
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://db:3306/mini_project";
        String username = "root";
        String password = "root123";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("MySQL Connected Successfully!");

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            System.out.println("\nStudent Records:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("branch") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("email")
                );
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
