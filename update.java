
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class update {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/quiz_portal";
        String user = "root";
        String pass = "PRACHI@1209";
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the question ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter the new correct answer: ");
        String corr_ans = sc.nextLine();
        String sql = "UPDATE qb_table set corr_ans = ? WHERE id = ?";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, corr_ans);
            ps.setInt(2, id);
            ps.executeUpdate();
            ps.close();
            con.close();
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
