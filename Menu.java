import AdminManagement.Admin;
import CompanyManagement.Company;
import DataConnect1.DataConnect;
import UserManagement.User;
import java.sql.SQLException;
import java.util.Scanner;

public class Menu {
    static DataConnect db;

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        db = new DataConnect();

        if (db.con != null) {
            System.out.println("Welcome to CAREERLINK");
            while (true) {
                System.out.println("""

                        -----------------------------------------
                            Are you a user or an admin?
                            1 --> Admin
                            2 --> User
                            3 --> Company
                            4 --> Exit
                        -----------------------------------------
                                """);
                System.out.print("Enter your choice: ");
                String roleChoice = scanner.nextLine();

                switch (roleChoice) {
                    case "1":// Admin Login
                        Admin admin = new Admin();
                        if (admin.adminLogin()) {
                            adminMenu();
                        }
                        break;
                    case "2": // User Login/Signup
                        User user1 = new User();
                        userInteraction();
                        break;
                    case "3":
                        Company company = new Company();
                        company.companyMenu();
                        break;
                    case "4": {
                        // Exit
                        System.out.println("Exiting the system...");
                        System.out.println("THANK YOU FOR USING SYSTEM");
                        return;
                    }

                    default:
                        System.out.println("Invalid choice! Please choose either Admin or User.");
                }
            }
        } else {
            System.out.println("Connection Not Extablished");
        }
    }

    private static void userInteraction() throws Exception {
        Scanner scanner = new Scanner(System.in);
        db = new DataConnect();

        System.out.println("""

                -----------------------------------------
                1. Login to existing account
                2. Sign up for a new account
                3. Back to Main menu
                -----------------------------------------
                    """);
        System.out.print("Enter your choice: ");
        String userChoice = scanner.nextLine();
        User user = new User();
        switch (userChoice) {
            case "1":
                user.userLogin(db.con);

                break;

            case "2":
                user.userSignUp();
                break;
            case "3":
                System.out.println("Return to Main Menu");
                return;

            default:
                System.out.println("Invalid choice! Please try again.");
        }
    }

    public static void adminMenu() {
        try {
            db = new DataConnect();

            Admin a = new Admin();

            Scanner sc = new Scanner(System.in);
            boolean exit = false;

            while (!exit) {
                System.out.println("""
                                        Admin Menu:

                        -----------------------------------------
                            1 --> Generate User Report
                            2 --> Generate Company Report
                            3 --> Add Company
                            4 --> Update Company
                            5 --> Delete Company
                            6 --> View All Company
                            7 --> View All Users
                            8 --> Delete User
                            9 --> View Login History
                           10 --> Logout
                        -----------------------------------------

                                """);

                System.out.print("Select an option: ");

                String choice = sc.nextLine();

                switch (choice) {
                    case "1":
                        System.out.print("Enter User ID for report: ");
                        int userId = sc.nextInt();

                        Admin.generateUserReport(userId);
                    case "2":
                        System.out.print("Enter Company ID for report: ");
                        int companyId = sc.nextInt();
                        Admin.generateCompanyReport(companyId);
                        break;

                    case "3":
                        Admin.addCompany();
                        break;

                    case "4":
                        Admin.updateCompany();
                        break;

                    case "5":
                        Admin.deleteCompany();
                        break;

                    case "6":
                        Admin.viewAllCompanies();

                        break;

                    case "7":
                        Admin.viewAllUsers();
                        break;

                    case "8":
                        Admin.deleteUser();
                        break;

                    case "9":
                        Admin.viewLoginHistory();
                        break;
                    case "10":
                        System.out.println("Logout...");
                        exit = true;
                        break;

                    default:
                        System.out.println("Invalid option. Please try again.");
                        break;
                }
            }

            sc.close();

        } catch (SQLException e) {
            // e.printStackTrace();
            System.out.println("Error connecting to the database.");
        } catch (Exception e) {
            // e.printStackTrace();
            System.out.println("Error executing admin methods.");
        }
    }

}