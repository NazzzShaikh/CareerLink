package AdminManagement;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import DataConnect1.DataConnect;

public class Admin {
   static DataConnect dc;
    PreparedStatement pst;


    public Admin() throws Exception {
      dc=new DataConnect();
    }

    public static boolean adminLogin() throws Exception {


        Scanner sc = new Scanner(System.in);
        System.out.println("ADMIN LOGIN");

        System.out.print("Enter Admin username: ");
        String userName = sc.nextLine();

        System.out.print("Enter Admin password: ");
        String password = sc.nextLine();
        String sql = "SELECT * FROM admin WHERE admin_username = ? AND admin_password = ?";
        PreparedStatement pstmt = dc.con.prepareStatement(sql);
        pstmt.setString(1, userName);
        pstmt.setString(2, password);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            System.out.println("LOGIN SUCCESS");
            System.out.println("WELCOME " + rs.getString("admin_username"));
            return true;
        } else {
            System.out.println("LOGIN FAILED");
            System.out.println("INVALID USERNAME OR PASSWORD");
        }
        return false;
    }

    public static void adminLogout() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your username to logout: ");
        String userName = sc.nextLine();

        if (userName.equals(userName)) {

            System.out.println("Admin logged out successfully.");
        } else {
            System.out.println("Username does not match the currently logged-in admin.");
        }

    }

    public static void addCompany() throws SQLException {
    

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Company Name: ");
        String companyName = scanner.nextLine();

        System.out.print("Enter Company Field: ");
        String companyField = scanner.nextLine();

        System.out.print("Enter Company Email: ");
        String companyEmail = scanner.nextLine();

        System.out.print("Enter Company Password: ");
        String companyPassword = scanner.nextLine();

        System.out.print("Enter Company Phone Number: ");
        String companyPhoneNumber = scanner.nextLine();

        System.out.print("Enter Number of Vacancies: ");
        int numberOfVacancies = scanner.nextInt();

        String query = "INSERT INTO companies (company_name, company_field, company_email, company_password, company_phone_number, number_of_vacancies) "
                +
                "VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement pstmt = dc.con.prepareStatement(query);
        pstmt.setString(1, companyName);
        pstmt.setString(2, companyField);
        pstmt.setString(3, companyEmail);
        pstmt.setString(4, companyPassword);
        pstmt.setString(5, companyPhoneNumber);
        pstmt.setInt(6, numberOfVacancies);

        pstmt.executeUpdate();
        System.out.println("Company added successfully.");

    }

    public static void updateCompany() throws SQLException {
        Scanner scanner = new Scanner(System.in);
    
        System.out.print("Enter Company ID to update: ");
        int companyId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter new Company Name: ");
        String companyName = scanner.nextLine();

        System.out.print("Enter new Company Field: ");
        String companyField = scanner.nextLine();

        System.out.print("Enter new Company Email: ");
        String companyEmail = scanner.nextLine();

        System.out.print("Enter new Company Password: ");
        String companyPassword = scanner.nextLine();

        System.out.print("Enter new Company Phone Number: ");
        String companyPhoneNumber = scanner.nextLine();

        System.out.print("Enter new Number of Vacancies: ");
        int numberOfVacancies = scanner.nextInt();

        String query = "UPDATE companies SET company_name = ?, company_field = ?, company_email = ?, company_password = ?, "
                +
                "company_phone_number = ?, number_of_vacancies = ? WHERE company_id = ?";
        PreparedStatement pstmt = dc.con.prepareStatement(query);
        pstmt.setString(1, companyName);
        pstmt.setString(2, companyField);
        pstmt.setString(3, companyEmail);
        pstmt.setString(4, companyPassword);
        pstmt.setString(5, companyPhoneNumber);
        pstmt.setInt(6, numberOfVacancies);
        pstmt.setInt(7, companyId);

        int rowsAffected = pstmt.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("Company updated successfully.");
        } else {
            System.out.println("No company found with the given ID.");
        }

    }

    public static void deleteCompany() throws SQLException {
       
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Company ID to delete: ");
        int companyId = scanner.nextInt();

        String query = "DELETE FROM companies WHERE company_id = ?";
        PreparedStatement pstmt = dc.con.prepareStatement(query);
        pstmt.setInt(1, companyId);

        int rowsAffected = pstmt.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("Company deleted successfully.");
        } else {
            System.out.println("No company found with the given ID.");
        }

    }

    public static void deleteUser() throws SQLException {
        Scanner scanner = new Scanner(System.in);
       
        System.out.print("Enter User ID to delete: ");
        int userId = scanner.nextInt();

        String query = "DELETE FROM users WHERE user_id = ?";
        PreparedStatement pstmt = dc.con.prepareStatement(query);
        pstmt.setInt(1, userId);

        int rowsAffected = pstmt.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("User deleted successfully.");
        } else {
            System.out.println("No user found with the given ID.");
        }

    }

    public static void viewAllCompanies() throws SQLException {

    
        String query = "SELECT * FROM company";
        Statement stmt = dc.con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            System.out.println("Company ID: " + rs.getInt("company_id"));
            System.out.println("Company Name: " + rs.getString("company_name"));
            System.out.println("Company Field: " + rs.getString("company_field"));
            System.out.println("Email: " + rs.getString("company_email"));
            System.out.println("Phone: " + rs.getString("company_phone_number"));
            System.out.println("Vacancies: " + rs.getInt("number_of_vacancies"));
            System.out.println("---------------------------");
        }

    }

    public static void viewAllUsers() throws SQLException {
    
        String query = "SELECT * FROM users";
        Statement stmt = dc.con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            System.out.println("User ID: " + rs.getInt("user_id"));
            System.out.println("Username: " + rs.getString("user_username"));
            System.out.println("Full Name: " + rs.getString("user_fullname"));
            System.out.println("Email: " + rs.getString("user_email"));
            System.out.println("Phone: " + rs.getString("user_phone_number"));
            System.out.println("---------------------------");
        }

    }

    public static void generateUserReport(int userId) throws SQLException {
       
        String query = "SELECT user_id, user_username, user_fullname, user_email, user_phone_number FROM users WHERE user_id = ?";
        PreparedStatement pstmt = dc.con.prepareStatement(query);
        pstmt.setInt(1, userId);
        ResultSet rs = pstmt.executeQuery();

        // Generate the report for the specific user
        try (FileWriter writer = new FileWriter("user_report_" + userId + ".txt")) {
            // Write headers
            writer.write("User ID, Username, Full Name, Email, Phone Number\n");

            // Write user details if found
            if (rs.next()) {
                int id = rs.getInt("user_id");
                String username = rs.getString("user_username");
                String fullName = rs.getString("user_fullname");
                String email = rs.getString("user_email");
                String phoneNumber = rs.getString("user_phone_number");

                // Write the specific user’s data in a comma-separated format
                writer.write(id + ", " + username + ", " + fullName + ", " + email + ", " + phoneNumber + "\n");
                System.out.println("User report generated successfully for user ID: " + userId);
            } else {
                System.out.println("No user found with the given ID: " + userId);
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error generating user report.");
        }
    }

    public static void generateCompanyReport(int companyId) throws SQLException {
        
        String query = "SELECT company_id, company_name, company_field, company_email, company_phone_number " +
                "FROM companies WHERE company_id = ?";
        PreparedStatement pstmt = dc.con.prepareStatement(query);
        pstmt.setInt(1, companyId);
        ResultSet rs = pstmt.executeQuery();

        // Generate the report for the specific company
        try (FileWriter writer = new FileWriter("company_report_" + companyId + ".txt")) {
            // Write headers
            writer.write("Company ID, Company Name, Company Field, Email, Phone Number\n");

            // Write company details if found
            if (rs.next()) {
                int id = rs.getInt("company_id");
                String name = rs.getString("company_name");
                String field = rs.getString("company_field");
                String email = rs.getString("company_email");
                String phoneNumber = rs.getString("company_phone_number");

                // Write the specific company’s data in a comma-separated format
                writer.write(id + ", " + name + ", " + field + ", " + email + ", " + phoneNumber + "\n");
                System.out.println("Company report generated successfully for company ID: " + companyId);
            } else {
                System.out.println("No company found with the given ID: " + companyId);
            }
        } catch (IOException e) {

            System.out.println("Error generating company report.");
        }
    }

    public static void viewLoginHistory() throws SQLException {
       
        String query = "SELECT user_id, user_username, user_last_login FROM login_history";
        Statement stmt = dc.con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        System.out.println("Login History:");
        System.out.println("User ID | Username | Last Login");
        System.out.println("-----------------------------");

        while (rs.next()) {
            int userId = rs.getInt("user_id");
            String username = rs.getString("user_username");
            String lastLogin = rs.getString("user_last_login");

            // Display each login history record
            System.out.println(userId + " | " + username + " | " + lastLogin);
        }
    }
}
