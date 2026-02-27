import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Batches {

    public static void main(String[] args) {

        // Database credentials
        String url = "jdbc:mysql://localhost:3306/testing";
        String user = "root";
        String password = "PRACHI@1209";

        Connection con = null;
        PreparedStatement ps = null;

        try {

            // 1. Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create Connection
            con = DriverManager.getConnection(url, user, password);

            // Turn OFF auto commit (important for batch)
            con.setAutoCommit(false);

            // 3. Prepare SQL Query
            String sql = "INSERT INTO student VALUES (?, ?, ?)";
            ps = con.prepareStatement(sql);

            // -------- First Record --------
            ps.setInt(1, 101);
            ps.setString(2, "Rahul");
            ps.setInt(3, 85);

            // Add this set to batch
            ps.addBatch();

            // -------- Second Record --------
            ps.setInt(1, 102);
            ps.setString(2, "Amit");
            ps.setInt(3, 90);
            ps.addBatch();

            // -------- Third Record --------
            ps.setInt(1, 103);
            ps.setString(2, "Sneha");
            ps.setInt(3, 88);
            ps.addBatch();

            // 4. Execute Batch
            int[] result = ps.executeBatch();

            // 5. Commit transaction
            con.commit();

            System.out.println("Batch executed successfully!");
            System.out.println("Number of records inserted: " + result.length);

        } catch (Exception e) {

            try {
                // Rollback if any error occurs
                con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }

        finally {

            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}