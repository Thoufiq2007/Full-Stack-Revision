package Day 8.W1Set2QP;
import java.sql.*;
import java.util.Scanner;

class EmployeeManagement {

    static void insertEmployee(int id, String name, String designation, String dept, double salary) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("INSERT INTO employees VALUES (?, ?, ?, ?, ?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, designation);
        ps.setString(4, dept);
        ps.setDouble(5, salary);
        ps.executeUpdate();
        System.out.println("Employee Added Successfully");
        con.close();
    }

    static void displayEmployees() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employees");

        while (rs.next()) {
            System.out.println(rs.getInt("employee_id") + " " +
                    rs.getString("employee_name") + " " +
                    rs.getString("designation") + " " +
                    rs.getString("department") + " " +
                    rs.getDouble("salary"));
        }

        con.close();
    }

    static void updateEmployee(int id, double salary) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("UPDATE employees SET salary=? WHERE employee_id=?");
        ps.setDouble(1, salary);
        ps.setInt(2, id);
        ps.executeUpdate();
        System.out.println("Employee Updated Successfully");
        con.close();
    }

    static void deleteEmployee(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("DELETE FROM employees WHERE employee_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Employee Deleted Successfully");
        con.close();
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    insertEmployee(id, name, designation, dept, salary);
                    break;

                case 2:
                    displayEmployees();
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int uid = sc.nextInt();
                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();
                    updateEmployee(uid, newSalary);
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int did = sc.nextInt();
                    deleteEmployee(did);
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