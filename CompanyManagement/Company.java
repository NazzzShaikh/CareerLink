package CompanyManagement;

import DataConnect1.DataConnect;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;



public class Company {
    int company_id;
    String company_name;
    String company_field;
    String company_email;
    String company_password;
    String company_phone_number;
    int numberOfVacancies = 0;
    DataConnect dc;
    PreparedStatement pst;
    Scanner sc = new Scanner(System.in);

    public Company() throws Exception {
        dc = new DataConnect();
    }

    boolean companyLogin() throws Exception {

        System.out.println("company Login");
        System.out.println();

        System.out.print("Enter company email : ");
        String companyemail = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        String sql = "SELECT * FROM company WHERE  company_email = ? AND company_password = ? ";
        PreparedStatement pstmt = dc.con.prepareStatement(sql);
        pstmt.setString(1, companyemail);
        pstmt.setString(2, password);
        ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {
            company_id = rs.getInt(1);
            company_name = rs.getString(2);
            company_field = rs.getString(3);
            company_email = rs.getString(4);
            company_password = rs.getString(5);
            company_phone_number = rs.getString(6);
            numberOfVacancies = rs.getInt(7);
            System.out.println("LOGIN SUCCESS");
            return true;

        } else {
            System.out.println("LOGIN FAILED");
            System.out.println("INVALID USERNAME OR PASSWORD");
            return false;
        }

    }

    void display_company() throws SQLException {
        String sql = "SELECT * FROM company where company_id = " + company_id + " ";
        pst = dc.con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();
        System.out.println("Company detail");
        System.out.printf("%-4s %-20s %-15s %-25s %-16s %-20s%n",
                "ID", "Company Name", "Field", "Email", "Phone Number", "Vacancies");
        System.out.println(
                "-------------------------------------------------------------------------------------------------------");
        while (rs.next()) {
            System.out.printf("%-4d %-20s %-15s %-25s %-16s %-20d%n",
                    rs.getInt("company_id"), rs.getString("company_name"), rs.getString("company_field"),
                    rs.getString("company_email"), rs.getString("company_phone_number"),
                    rs.getInt("number_of_vacancies"));
        }
    }

    void addCompany() throws SQLException {
        System.out.println("Enter Company Name :");
        String companyName = sc.nextLine();
        System.out.println("Enter Company Field :");
        String companyField = sc.nextLine();
        System.out.println("Enter Company Email :");
        String companyEmail = sc.nextLine();
        System.out.println("Enter Company Password :");
        String companyPassword = sc.nextLine();
        System.out.println("Enter Company Phone Number :");
        String companyPhoneNumber = sc.nextLine();
        System.out.println("Enter Number of Vacancies :");
        int numberOfVacancies = sc.nextInt();
        sc.nextLine();
        String sql = "INSERT INTO company (company_name, company_field, company_email, company_password, company_phone_number, number_of_vacancies) VALUES (?, ?, ?, ?, ?, ?)";
        pst = dc.con.prepareStatement(sql);
        pst.setString(1, companyName);
        pst.setString(2, companyField);
        pst.setString(3, companyEmail);
        pst.setString(4, companyPassword);
        pst.setString(5, companyPhoneNumber);
        pst.setInt(6, numberOfVacancies);

        int rowsInserted = pst.executeUpdate();
        if (rowsInserted > 0) {
            System.out.println("Company added successfully");
        } else {
            System.out.println("Failed to add Company");
        }
    }

    void removeCompany() throws Exception {

        String delete = "delete  from company where company_id= " + company_id + " ";
        pst = dc.con.prepareStatement(delete);
        pst.setInt(1, company_id);
        int rs = pst.executeUpdate();
        if (rs > 0) {
            System.out.println("Data deleted");
        } else {
            System.out.println("Data not deleted");

        }

    }

    void updateCompanyDetails() throws Exception {
        System.out.println("Enter company name to update else enter ");
        String companyName = sc.nextLine();
        System.out.println("Enter  new company field to update else enter ");
        String companyField = sc.nextLine();
        System.out.println("Enter new company email to update else enter");
        String comapanyEmail = sc.nextLine();
        System.out.println("Enter new company password to update else enter ");
        String companyPassword = sc.nextLine();
        System.out.println("Enter new company  phone number to update else enter ");
        String companyPhoneNumber = sc.nextLine();
        System.out.println("Enter  new number of vacancies to update else 0 ");
        int companyVacancies = sc.nextInt();
        sc.nextLine();
        if (companyName.equals("")) {
            companyName = company_name;
        } else {
            company_name = companyName;
        }

        if (companyField.equals("")) {
            companyField = company_field;
        } else {
            company_field = companyField;
        }

        if (comapanyEmail.equals("")) {
            comapanyEmail = company_email;
        } else {
            company_email = comapanyEmail;
        }

        if (companyPassword.equals("")) {
            companyPassword = company_password;
        } else {
            company_password = companyPassword;
        }

        if (companyPhoneNumber.equals("")) {
            companyPhoneNumber = company_phone_number;
        } else {
            company_phone_number = companyPhoneNumber;
        }
        if (companyVacancies == 0) {
            companyVacancies = numberOfVacancies;
        } else {
            numberOfVacancies = companyVacancies;
        }

        String update = "update company set company_name = ? , company_field=?, company_email=?, company_password=?, company_phone_number=?, number_of_vacancies=?  where company_id="
                + company_id;
        pst = dc.con.prepareStatement(update);
        pst.setString(1, companyName);
        pst.setString(2, companyField);
        pst.setString(3, comapanyEmail);
        pst.setString(4, companyPassword);
        pst.setString(5, companyPhoneNumber);
        pst.setInt(6, companyVacancies);
        int rs = pst.executeUpdate();
        if (rs > 0) {
            System.out.println("Update success");
        } else {
            System.out.println("Can't update");
        }

    }

    int viewApplication() throws Exception {
        String view = "{Call  viewApplication(?,?,?,?,?)}";
        CallableStatement cst = dc.con.prepareCall(view);
        cst.setInt(1, company_id);
         boolean flag =cst.execute();
         if(flag){

        System.out.println("Application_id: " + cst.getInt(2));
        System.out.println("User_id: " + cst.getInt(3));
        System.out.println("User_name: " + cst.getString(4));
        System.out.println("Campany_name: " + cst.getString(5));
        return cst.getInt(3);
    }else{
        return 0;
    }

    }

    void display() throws SQLException {
        String sql = "SELECT * FROM company";
        pst = dc.con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();
        System.out.println("Company List");
        System.out.printf("%-4s %-20s %-15s %-25s %-16s %-20s%n",
                "ID", "Company Name", "Field", "Email", "Phone Number", "Vacancies");
        System.out.println(
                "-------------------------------------------------------------------------------------------------------");
        while (rs.next()) {
            System.out.printf("%-4d %-20s %-15s %-25s %-16s %-20d%n",
                    rs.getInt("company_id"), rs.getString("company_name"), rs.getString("company_field"),
                    rs.getString("company_email"), rs.getString("company_phone_number"),
                    rs.getInt("number_of_vacancies"));
        }
    }

    public void viewAplicationUsers() throws Exception {
        int userId = viewApplication();
        String query = "SELECT * FROM user WHERE user_id = ?";
        PreparedStatement pstmt = dc.con.prepareStatement(query);
        pstmt.setInt(1, userId);
        ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {
            System.out.println("User ID: " + rs.getInt("user_id"));
            System.out.println("Username: " + rs.getString("user_username"));
            System.out.println("Full Name: " + rs.getString("user_fullname"));
            System.out.println("Email: " + rs.getString("user_email"));
            System.out.println("Phone Number: " + rs.getString("user_phone_number"));
            // System.out.println("Resume: " + rs.getString("user_resume"));

            System.out.println("\nDo you want to accept this user? (yes/no): ");
            String decision = new java.util.Scanner(System.in).nextLine();

            if (decision.equalsIgnoreCase("yes")) {
                acceptUser(rs);
            } else {
                rejectUser(rs);
            }
        } else {
            System.out.println("User not found.");
        }
    }

    private void acceptUser(ResultSet rs) throws SQLException {
        String insertAccepted = "INSERT INTO accepted_user (user_id, user_username, company_id,company_name) VALUES (?, ?, ?, ?)";
        String view = "{Call  viewApplication(?,?,?,?,?)}";
        CallableStatement cst = dc.con.prepareCall(view);
        cst.setInt(1, company_id);
        cst.execute();

        int Application_id = cst.getInt(2);
        int User_id = cst.getInt(3);
        String User_name = cst.getString(4);
        String company_name = cst.getString(5);

        PreparedStatement pstmt = dc.con.prepareStatement(insertAccepted);

        pstmt.setInt(1, User_id);
        pstmt.setString(2, User_name);
        pstmt.setInt(3, company_id);
        pstmt.setString(4, company_name);
        pstmt.executeUpdate();

        System.out.println("User accepted and added to the accepted_user table.");
        String update = "UPDATE job_applied_to SET application_status='Accepted' WHERE user_id=?";
        PreparedStatement ps = dc.con.prepareStatement(update);
        ps.setInt(1, Application_id);
        int NT = ps.executeUpdate();
        if (NT > 0) {
            System.out.println("Application status updated to 'Accepted'");
        } else {
            System.out.println("Application status not updated");
        }
    }

    private void rejectUser(ResultSet rs) throws SQLException {
        String insertRejected = "INSERT INTO rejected_user (user_id, user_username,company_id ,company_name) VALUES (?, ?, ?, ?)";

        // System.out.println("Enter Company id: ");
        // int companyId = sc.nextInt();
        String view = "{Call  viewApplication(?,?,?,?,?)}";
        CallableStatement cst = dc.con.prepareCall(view);
        cst.setInt(1, company_id);
        cst.execute();

        int Application_id = cst.getInt(2);
        int User_id = cst.getInt(3);
        String User_name = cst.getString(4);
        String company_name = cst.getString(5);

        PreparedStatement pstmt = dc.con.prepareStatement(insertRejected);

        pstmt.setInt(1, User_id);
        pstmt.setString(2, User_name);
        pstmt.setInt(3, company_id);
        pstmt.setString(4, company_name);
        pstmt.executeUpdate();

        System.out.println("User Rejected and added to the rejected_user table.");
        String update = "UPDATE job_applied_to SET application_status='Rejected' WHERE user_id=?";
        PreparedStatement ps = dc.con.prepareStatement(update);
        ps.setInt(1, Application_id);
        int NT = ps.executeUpdate();
        if (NT > 0) {
            System.out.println("Application status updated to 'Rejected'");
        } else {
            System.out.println("Application status not updated");
        }
    }

    public void companyMenu() throws Exception {
        String choice;
        boolean b = true;
        while (b) {

            System.out.println("""

                    -----------------------------------------
                    1. Login to existing account
                    2. Sign up for a new account
                    3. back to main Menu
                    -----------------------------------------

                        """);
            System.out.print("Enter your choice: ");
            String userChoice = sc.nextLine();

            switch (userChoice) {
                case "1":
                    if (companyLogin()) {
                        do {
                            System.out.println("""
                                Company Management System
                        -----------------------------------------
                            1 --> View Company
                            2 --> View Applications
                            3 --> Manage Applied Application
                            4 --> Update Company Details
                            5 --> Delete Company
                            6 --> Logout
                        -----------------------------------------

                                """);

                            System.out.print("Enter your choice: ");
                            choice = sc.nextLine();
                          

                            switch (choice) {
                                case "1":
                                    display_company();
                                    break;
                                case "2":
                                viewApplication();
                                    break;
                                case "3":
                                viewAplicationUsers();

                                    break;
                                case "4":
                                updateCompanyDetails();

                                    break;
                                case "5":
                                    removeCompany();
                                    break;

                                case "6":
                                    System.out.println("Logout....");
                                    break;
                                default:
                                    System.out.println("Invalid choice. Please try again.");
                                    break;
                            }
                        } while (choice.equals("6"));
                    } else {
                        System.out.println("login failed");
                    }
                    break;

                case "2":
                    addCompany();
                    break;
                case "3":

                    b = false;
                default:
                    System.out.println("enter valied choice");

                    break;
            }
        }

    }

}