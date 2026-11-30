package Day 8;

import java.sql.*;
import java.util.Scanner;

class StudentManagement {

    static void insertStudent(int id, String name, int age, String dept, double marks) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("INSERT INTO students VALUES (?, ?, ?, ?, ?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, age);
        ps.setString(4, dept);
        ps.setDouble(5, marks);
        ps.executeUpdate();
        System.out.println("Student Added Successfully");
        con.close();
    }

    static void displayStudents() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while (rs.next()) {
            System.out.println(rs.getInt("student_id") + " " +
                    rs.getString("student_name") + " " +
                    rs.getInt("age") + " " +
                    rs.getString("department") + " " +
                    rs.getDouble("marks"));
        }

        con.close();
    }

    static void updateStudent(int id, double marks) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("UPDATE students SET marks=? WHERE student_id=?");
        ps.setDouble(1, marks);
        ps.setInt(2, id);
        ps.executeUpdate();
        System.out.println("Student Updated Successfully");
        con.close();
    }

    static void deleteStudent(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE student_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Student Deleted Successfully");
        con.close();
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    insertStudent(id, name, age, dept, marks);
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int uid = sc.nextInt();
                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();
                    updateStudent(uid, newMarks);
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int did = sc.nextInt();
                    deleteStudent(did);
                    break;

                case 5:
                    System.out.println("Exit");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}