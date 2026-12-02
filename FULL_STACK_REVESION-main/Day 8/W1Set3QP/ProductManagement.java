package Day 8.W1Set3QP;

import java.sql.*;
import java.util.Scanner;

class ProductManagement {

    static void insertProduct(int id, String name, String category, double price, int quantity) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("INSERT INTO products VALUES (?, ?, ?, ?, ?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, category);
        ps.setDouble(4, price);
        ps.setInt(5, quantity);
        ps.executeUpdate();
        System.out.println("Product Added Successfully");
        con.close();
    }

    static void displayProducts() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while (rs.next()) {
            System.out.println(rs.getInt("product_id") + " " +
                    rs.getString("product_name") + " " +
                    rs.getString("category") + " " +
                    rs.getDouble("price") + " " +
                    rs.getInt("stock_quantity"));
        }

        con.close();
    }

    static void updateProduct(int id, double price) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("UPDATE products SET price=? WHERE product_id=?");
        ps.setDouble(1, price);
        ps.setInt(2, id);
        ps.executeUpdate();
        System.out.println("Product Updated Successfully");
        con.close();
    }

    static void deleteProduct(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("DELETE FROM products WHERE product_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Product Deleted Successfully");
        con.close();
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Stock Quantity: ");
                    int quantity = sc.nextInt();
                    insertProduct(id, name, category, price, quantity);
                    break;

                case 2:
                    displayProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    int uid = sc.nextInt();
                    System.out.print("Enter New Price: ");
                    double newPrice = sc.nextDouble();
                    updateProduct(uid, newPrice);
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int did = sc.nextInt();
                    deleteProduct(did);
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