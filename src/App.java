import java.sql.*;
import java.util.Scanner;

public class App {
    static String url = "jdbc:mysql://localhost:3306/hotel_db";
    static String user = "root";
    static String password = "#Supriya123";

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = DriverManager.getConnection(url, user, password);
        System.out.println("Connected to Hotel DB!");

        while (true) {
            System.out.println("\n--- HOTEL MANAGEMENT ---");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View Customers");
            System.out.println("4. Check-Out");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM rooms");
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | Rs." + rs.getDouble(3) + " | " + rs.getString(4));
                }
            } else if (ch == 2) {
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Phone: "); String phone = sc.nextLine();
                System.out.print("Aadhar: "); String aadhar = sc.nextLine();
                System.out.print("Room No: "); int room = sc.nextInt(); sc.nextLine();
                System.out.print("Check-In (YYYY-MM-DD): "); String cin = sc.nextLine();
                System.out.print("Check-Out (YYYY-MM-DD): "); String cout = sc.nextLine();

                PreparedStatement ps = con.prepareStatement("INSERT INTO customers(name,phone,aadhar,room_no,check_in,check_out) VALUES(?,?,?,?,?,?)");
                ps.setString(1, name); ps.setString(2, phone); ps.setString(3, aadhar);
                ps.setInt(4, room); ps.setString(5, cin); ps.setString(6, cout);
                ps.executeUpdate();

                con.createStatement().executeUpdate("UPDATE rooms SET status='Booked' WHERE room_no=" + room);
                System.out.println("Room Booked Successfully!");
            } else if (ch == 3) {
                ResultSet rs = con.createStatement().executeQuery("SELECT * FROM customers");
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getString(3) + " | Room: " + rs.getInt(5));
                }
            } else if (ch == 4) {
                System.out.print("Room No to Check-Out: "); int room = sc.nextInt();
                con.createStatement().executeUpdate("UPDATE rooms SET status='Available' WHERE room_no=" + room);
                con.createStatement().executeUpdate("DELETE FROM customers WHERE room_no=" + room);
                System.out.println("Checked-Out Successfully!");
            } else if (ch == 5) {
                break;
            }
        }
        con.close();
        sc.close();
    }
}