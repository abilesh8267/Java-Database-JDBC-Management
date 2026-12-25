
import java.sql.*;
import java.util.Scanner;

public class Main {

    static final String URL =
        "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Connection getConnection()
            throws SQLException {
        return DriverManager.getConnection(
            URL, USER, PASSWORD
        );
    }

    static void addStudent(
            int id, String name, String dept) {

        String sql =
            "INSERT INTO students VALUES (?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, dept);

            ps.executeUpdate();
            System.out.println("Student added!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void viewStudents() {

        String sql = "SELECT * FROM students";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getString("department")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void updateStudent(
            int id, String name, String dept) {

        String sql =
            "UPDATE students SET name=?, department=? WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, dept);
            ps.setInt(3, id);

            ps.executeUpdate();
            System.out.println("Student updated!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student deleted!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    addStudent(id, name, dept);
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    System.out.print("ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("New Department: ");
                    String newDept = sc.nextLine();

                    updateStudent(uid, newName, newDept);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int did = sc.nextInt();
                    deleteStudent(did);
                    break;

                case 5:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
