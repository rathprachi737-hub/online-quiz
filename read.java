import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
public class read{
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/quiz_portal";
        String user="root";
        String pass="PRACHI@1209";
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the question id to read:");
        int id = sc.nextInt();
        sc.nextLine();
        String sql = "SELECT * FROM qb_table WHERE id = ?";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql); 
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("Question: " + rs.getString("ques"));
                System.out.println("Option A: " + rs.getString("opt_a"));
                System.out.println("Option B: " + rs.getString("opt_b"));
                System.out.println("Option C: " + rs.getString("opt_c"));
                System.out.println("Option D: " + rs.getString("opt_d"));
                System.out.println("Correct Answer: " + rs.getString("corr_ans"));
            }
            con.close();
            ps.close();
            sc.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}