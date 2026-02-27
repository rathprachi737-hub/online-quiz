
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class insert {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/quiz_portal";
        String user = "root";
        String pass = "PRACHI@1209";

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the question: ");
        String ques = sc.nextLine();
        System.out.print("Enter option A: ");
        String opt_a = sc.nextLine();
        System.out.print("Enter option B: ");
        String opt_b = sc.nextLine();
        System.out.print("Enter option C: ");
        String opt_c = sc.nextLine();
        System.out.print("Enter option D: ");
        String opt_d = sc.nextLine();
        System.out.print("Enter the correct answer: ");
        String corr_ans = sc.nextLine();

        String sql = "INSERT INTO qb_table (ques, opt_a, opt_b, opt_c, opt_d, corr_ans) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, ques);
            ps.setString(2, opt_a);
            ps.setString(3, opt_b);
            ps.setString(4, opt_c);
            ps.setString(5, opt_d);
            ps.setString(6, corr_ans);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record inserted");

            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
