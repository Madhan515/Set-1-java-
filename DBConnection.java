package Day8Task;


import java.sql.*;
import java.util.Scanner;

// Database Connection Class
class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/college_db";
            String user = "root";
            String password = "MT0322152007";

            con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }

        return con;
    }

    public static void addStudent(Scanner sc) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter Student ID: ");
            ps.setInt(1, sc.nextInt());
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter Age: ");
            ps.setInt(3, sc.nextInt());
            sc.nextLine();

            System.out.print("Enter Department: ");
            ps.setString(4, sc.nextLine());

            System.out.print("Enter Marks: ");
            ps.setDouble(5, sc.nextDouble());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Added Successfully");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 2. View Students
    public static void viewStudents() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {

                System.out.println("Student ID: " +
                    rs.getInt("student_id"));

                System.out.println("Student Name: " +
                    rs.getString("student_name"));

                System.out.println("Age: " +
                    rs.getInt("age"));

                System.out.println("Department: " +
                    rs.getString("department"));

                System.out.println("Marks: " +
                    rs.getDouble("marks"));

                System.out.println("--------------------");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 3. Update Student
    public static void updateStudent(Scanner sc) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String sql = "UPDATE students SET marks = ? WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter New Marks: ");
            ps.setDouble(1, sc.nextDouble());

            System.out.print("Enter Student ID: ");
            ps.setInt(2, sc.nextInt());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully");
            } else {
                System.out.println("Student Not Found");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 4. Delete Student
    public static void deleteStudent(Scanner sc) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String sql = "DELETE FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter Student ID: ");
            ps.setInt(1, sc.nextInt());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully");
            } else {
                System.out.println("Student Not Found");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 5. Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    updateStudent(sc);
                    break;

                case 4:
                    deleteStudent(sc);
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        sc.close();
    }
}
