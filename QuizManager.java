
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class QuizManager {

    static String url = "jdbc:mysql://localhost:3306/quiz_portal";
    static String user = "root";
    static String pass = "PRACHI@1209";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            System.out.println("Error loading MySQL driver!");
            e.printStackTrace();
            return;
        }

        int choice;
        boolean running = true;

        while (running) {
            System.out.println("\n========== Quiz Portal Menu ==========");
            System.out.println("1. Read Questions");
            System.out.println("2. Insert Question");
            System.out.println("3. Update Question");
            System.out.println("4. Delete Question");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        readQuestions();
                        break;
                    case 2:
                        insertQuestion();
                        break;
                    case 3:
                        updateQuestion();
                        break;
                    case 4:
                        deleteQuestion();
                        break;
                    case 5:
                        System.out.println("Exiting Quiz Portal. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: Invalid input!");
                sc.nextLine(); // Clear invalid input
            }
        }
        sc.close();
    }

    // Read Questions
    static void readQuestions() {

        String sql = "SELECT * FROM qb_table";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("\nID: " + rs.getInt("id"));
                System.out.println("Question: " + rs.getString("ques"));
                System.out.println("A) " + rs.getString("opt_a"));
                System.out.println("B) " + rs.getString("opt_b"));
                System.out.println("C) " + rs.getString("opt_c"));
                System.out.println("D) " + rs.getString("opt_d"));
                System.out.println("Correct Answer: " + rs.getString("corr_ans"));
            }
            System.out.println("----------------------------------");

            if (rs.first()) {
                System.out.println("\nID: " + rs.getInt("id"));
                System.out.println("Question: " + rs.getString("ques"));
                System.out.println("A) " + rs.getString("opt_a"));
                System.out.println("B) " + rs.getString("opt_b"));
                System.out.println("C) " + rs.getString("opt_c"));
                System.out.println("D) " + rs.getString("opt_d"));
                System.out.println("Correct Answer: " + rs.getString("corr_ans"));
            }
            System.out.println("----------------------------------");

            if (rs.last()) {
                System.out.println("\nID: " + rs.getInt("id"));
                System.out.println("Question: " + rs.getString("ques"));
                System.out.println("A) " + rs.getString("opt_a"));
                System.out.println("B) " + rs.getString("opt_b"));
                System.out.println("C) " + rs.getString("opt_c"));
                System.out.println("D) " + rs.getString("opt_d"));
                System.out.println("Correct Answer: " + rs.getString("corr_ans"));
            }
            System.out.println("----------------------------------");

            if (rs.previous()) {
                System.out.println("\nID: " + rs.getInt("id"));
                System.out.println("Question: " + rs.getString("ques"));
                System.out.println("A) " + rs.getString("opt_a"));
                System.out.println("B) " + rs.getString("opt_b"));
                System.out.println("C) " + rs.getString("opt_c"));
                System.out.println("D) " + rs.getString("opt_d"));
                System.out.println("Correct Answer: " + rs.getString("corr_ans"));
            }
            System.out.println("----------------------------------");

            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert Question
    static void insertQuestion() {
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
        System.out.print("Enter the correct answer (A/B/C/D): ");
        String corr_ans = sc.nextLine();

        String sql = "INSERT INTO qb_table (ques, opt_a, opt_b, opt_c, opt_d, corr_ans) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, ques);
            ps.setString(2, opt_a);
            ps.setString(3, opt_b);
            ps.setString(4, opt_c);
            ps.setString(5, opt_d);
            ps.setString(6, corr_ans);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record inserted successfully!");

            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Question
    static void updateQuestion() {
        System.out.print("Enter the question ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter the new correct answer: ");
        String corr_ans = sc.nextLine();

        String sql = "UPDATE qb_table SET corr_ans = ? WHERE id = ?";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, corr_ans);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Question updated successfully!");
            } else {
                System.out.println("Question ID not found!");
            }

            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Question
    static void deleteQuestion() {
        System.out.print("Enter the question ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "DELETE FROM qb_table WHERE id = ?";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Question deleted successfully!");
            } else {
                System.out.println("Question ID not found!");
            }

            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
