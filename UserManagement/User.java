package UserManagement;

import DataConnect1.DataConnect;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class User {
    static int user_id;
    static String user_username;
    static String user_fullname;
    static String user_email;
    static String user_password;
    static String user_phone_number;
    static String user_created_at;
    static Clob user_resume;
    static DataConnect dc;
    static Scanner sc = new Scanner(System.in);
    private static ResultSet rs;
    static String fullName;
    static String user_skills;
    static String user_experience;

    public User(String user_username) {
        this.user_username = user_username;
        try {
            dc = new DataConnect();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public User() {
        try {
            dc = new DataConnect();

        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getUser_username() {
        return user_username;
    }

    public void setUser_username(String user_username) {
        this.user_username = user_username;
    }

    public String getUser_fullname() {
        return user_fullname;
    }

    public void setUser_fullname(String user_fullname) {
        this.user_fullname = user_fullname;
    }

    public String getUser_email() {
        return user_email;
    }

    public void setUser_email(String user_email) {
        this.user_email = user_email;
    }

    public String getUser_password() {
        return user_password;
    }

    public void setUser_password(String user_password) {
        this.user_password = user_password;
    }

    public String getUser_phone_number() {
        return user_phone_number;
    }

    public void setUser_phone_number(String user_phone_number) {
        this.user_phone_number = user_phone_number;
    }

    public String getUser_created_at() {
        return user_created_at;
    }

    public void setUser_created_at(String user_created_at) {
        this.user_created_at = user_created_at;
    }

    static void viewProfile() {
        try {
            String fetch = "Select  * from user where user_id =? and user_password = ?";
            PreparedStatement pst = dc.con.prepareStatement(fetch);
            pst.setInt(1, user_id);
            pst.setString(2, user_password);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                System.out.println("---------------Profile Details---------------");
                System.out.println("User ID: " + rs.getInt("user_id"));
                System.out.println("User name:  " + rs.getString("user_username"));
                System.out.println("USer Full name: " + "user_fullname");
                System.out.println("Email: " + rs.getString("user_email"));
                System.out.println("Contact: " + rs.getString("user_phone_number"));
                System.out.println("------------------------------------------------------------");

            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void deleteProfile() {
        try {
            System.out.println("Enter your  username");
            String username = sc.nextLine();
            System.out.println("Enter your password");
            String password = sc.nextLine();
            String del = "Delete from user where user_username=? and user_password=? ";
            PreparedStatement pstmt = dc.con.prepareStatement(del);
            int rs = pstmt.executeUpdate();
            if (rs > 0) {
                System.out.println("Profile with " + username + " is deleted");
            } else {
                System.out.println("Unable to delete right now");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void searchCompany() {
        System.out.println("""
                        Search Menu For Company
                -----------------------------------------
                    1 --> Search By Company Name
                    2 --> Search By Company Feild
                    3 --> Search By Company id
                -----------------------------------------

                        """);
        System.out.println("Enter your choice below: ");
        int choice = sc.nextInt();
        sc.nextLine();
        switch (choice) {
            case 1:
                try {
                    System.out.println("Enter company name");
                    String companyName = sc.nextLine();
                    String query = "SELECT * FROM company WHERE company_name=?";
                    PreparedStatement pstmt = dc.con.prepareStatement(query);
                    pstmt.setString(1, companyName);
                    ResultSet rs = pstmt.executeQuery();
                    rs.next();
                    if (rs != null) {
                        while (rs.next()) {
                            System.out.println("Comapany_id" + rs.getString("company_id"));
                            System.out.println("Comapany_name" + companyName);
                            System.out.println("Comapny_field: " + rs.getString("company_field"));
                            System.out.println("Comapny_email: " + rs.getNString("comapny_email"));
                            System.out.println("Comapny_phone: " + rs.getString("company_phone_number"));
                            System.out.println("Number_of_vacancies: " + rs.getInt("Number_of_vacancies"));

                        }
                    } else {
                        System.out.println("No company with " + companyName + " found");
                    }

                } catch (Exception e) {
                    System.out.println(e);
                }
                break;
            case 2:
                try {
                    System.out.println("Eter company field");
                    String companyField = sc.nextLine();
                    String query = "SELECT * FROM company WHERE company_field=?";
                    PreparedStatement pstmt = dc.con.prepareStatement(query);
                    pstmt.setString(1, companyField);
                    ResultSet rs = pstmt.executeQuery();
                    rs.next();
                    if (rs != null) {
                        while (rs.next()) {
                            System.out.println("Company_id" + rs.getString("company_id"));
                            System.out.println("Comapny_name: " + rs.getString("company_name"));
                            System.out.println("Comapny_field: " + rs.getString("company_field"));
                            System.out.println("Comapny_email: " + rs.getNString("company_email"));
                            System.out.println("Comapny_phone: " + rs.getString("company_phone_number"));
                            System.out.println("Number_of_vacancies: " + rs.getInt("Number_of_vacancies"));

                        }
                    } else {
                        System.out.println("No such company with field " + companyField + " found");

                    }
                } catch (Exception e) {
                    System.out.println(e);
                }
                break;
            case 3:
                System.out.println("going back to the user menu");
                return;
            default:
                System.out.println("Invalid choice");
                break;

        }
    }

    static File createResume(String name) throws IOException {
        File F = new File(name + ".txt");
        FileWriter writer = new FileWriter(F);

        writer.write("Resume\n");
        System.out.println("createing Resume");
        writer.write("============================\n\n");

        // Personal Information
        System.out.print("Name :");
        writer.write("Name: " + sc.nextLine() + "\n");
        System.out.print("Address :");
        writer.write("Address: " + sc.nextLine() + "\n");
        System.out.print("Phone :");
        writer.write("Phone: " + sc.nextLine() + "\n");
        System.out.print("Email :");
        writer.write("Email: " + sc.nextLine() + "\n\n");

        // Education
        writer.write("Education:\n");
        System.out.print("Education :");
        writer.write(sc.nextLine() + "\n\n");

        // Work Experience
        writer.write("Experience:\n");
        System.out.print("Experience: ");
        writer.write(sc.nextLine() + "\n\n");

        // Skills
        writer.write("Skills:\n");
        System.out.print("Skills: ");
        writer.write(sc.nextLine() + "\n\n");

        // Achievements
        writer.write("Achievements:\n");
        System.out.print("Achievements :");
        writer.write(sc.nextLine() + "\n\n");

        // Hobbies
        writer.write("Hobbies:\n");
        System.out.print("Hobbies : ");
        writer.write(sc.nextLine() + "\n\n");

        writer.write("============================\n");
        writer.write("End of Resume\n");

        System.out.println("Resume created successfully.");
        writer.close();
        return F;

    }

    public static void viewAllCompanies() throws SQLException {
        // Define the SQL query to retrieve all companies
        String query = "SELECT * FROM company";

        // Create a statement object to execute the query
        Statement stmt = dc.con.createStatement();

        // Execute the query and obtain the result set
        ResultSet rs = stmt.executeQuery(query);

        // Print table header
        System.out.printf("%-10s %-20s %-20s %-30s %-15s %-10s%n",
                "Company ID", "Company Name", "Company Field", "Email", "Phone", "Vacancies");
        System.out.println(
                "---------------------------------------------------------------------------------------------");

        // Iterate through the result set and display company information in a tabular
        // format
        while (rs.next()) {
            System.out.printf("%-10d %-20s %-20s %-30s %-15s %-10d%n",
                    rs.getInt("company_id"),
                    rs.getString("company_name"),
                    rs.getString("company_field"),
                    rs.getString("company_email"),
                    rs.getString("company_phone_number"),
                    rs.getInt("number_of_vacancies"));
        }
    }

    public static void applyForJob() {
        try {
            viewAllCompanies();
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the company id you want to apply for:");
            int company_id = sc.nextInt();
            String company_name = null;
            boolean flag = true;
            while (flag) {
                String fetchCompanyName = "Select  * from company where company_id =?";
                PreparedStatement pst = dc.con.prepareStatement(fetchCompanyName);
                pst.setInt(1, company_id);
                ResultSet rs = pst.executeQuery();
                rs.next();
                if (rs != null) {
                    flag = false;
                    company_name = rs.getString("company_name");
                    String query = "INSERT INTO job_applied_to (user_id,user_username , company_id, company_name , application_resume) Values (?,?,?,?,?)";
                    PreparedStatement pst1 = dc.con.prepareStatement(query);
                    pst1.setInt(1, user_id);
                    pst1.setString(2, user_username);
                    pst1.setInt(3, company_id);
                    pst1.setString(4, company_name);
                    pst1.setClob(5, user_resume);
                    int r = pst1.executeUpdate();
                    if (r > 0) {
                        System.out.println("You have successfully applied for the job at " + company_name);
                        return;
                    }
                } else {
                    System.out.println("Company id Not found");
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static void viewYouApplication() {
        String sql = "select * from job_applied_to where user_username=?";
        try {
            PreparedStatement pst = dc.con.prepareStatement(sql);
            pst.setString(1, user_username);
            // Create a statement object to execute the query
            rs = pst.executeQuery();
            // Print table header
            System.out.printf("%-15s %-10s %-20s %-10s %-20s %-30s %-20s %-15s%n",
                    "Application ID", "User ID", "Username", "Company ID", "Company Name",
                    "Resume", "Application Date", "Status");
            System.out.println(
                    "-------------------------------------------------------------------------------------------------------------");

            // Iterate through the result set and display job application information in a
            // tabular format
            while (rs.next()) {
                System.out.printf("%-15d %-10d %-20s %-10d %-20s %-30s %-20s %-15s%n",
                        rs.getInt("application_id"),
                        rs.getInt("user_id"),
                        rs.getString("user_username"),
                        rs.getInt("company_id"),
                        rs.getString("company_name"),
                        rs.getString("application_resume"),
                        rs.getString("application_date"),
                        rs.getString("application_status"));
            }
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e);
        }
    }

    // Display all the bio details using user_id
    static void viewBio() {
        try {
            System.out.println("enter your id :");
            int id = sc.nextInt();
            String fetch = "Select * from  bio where user_id=?";
            PreparedStatement pstmt = dc.con.prepareStatement(fetch);
            pstmt.setInt(1, id);
            ResultSet rs1 = pstmt.executeQuery();
            if (rs1 != null) {
                System.out.println("----------Bio Details----------");
                System.out.println("User_id: " + rs.getInt("user_id"));
                System.out.println("User_fullName: " + rs.getString("user_fullname"));
                System.out.println("User_skills: " + rs.getString("user_skills"));
                System.out.println("User_experience: " + rs.getString("user_experience"));
                System.out.println("------------------------------------------------------------");

            }
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    private static void updateBio() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Insert new Full name to Update else Enter : ");
        String newfullName = scanner.nextLine();
        System.out.print("insert new Skills to update else Enter : ");
        String newSkills = scanner.nextLine();
        System.out.print("Insert new Experience to Update else Enter: ");
        String newExperience = scanner.nextLine();
        if (newfullName.equals("")) {
            newfullName = fullName;
        } else {
            fullName = newfullName;
        }
        if (newSkills.equals("")) {
            newSkills = user_skills;
        } else {
            user_skills = newSkills;
        }
        if (newExperience.equals("")) {
            newExperience = user_experience;
        } else {
            user_experience = newExperience;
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

    // Prompts user to make bio
    static void makeBio() {
        try {
            System.out.println("Enter your user_id");
            user_id = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter your fullname");
            user_fullname = sc.nextLine();
            System.out.println("Enter your skils");
            user_skills = sc.nextLine();
            System.out.println("Enter your experience");
            user_experience = sc.nextLine();
            String insert = "insert into bio values(?,?,?,?)";
            PreparedStatement pstmt = dc.con.prepareStatement(insert);
            pstmt.setInt(1, user_id);
            pstmt.setString(2, user_fullname);
            pstmt.setString(3, user_skills);
            pstmt.setString(4, user_experience);
            int rs = pstmt.executeUpdate();
            if (rs > 0) {
                System.out.println("Insert successful");
            } else {
                System.out.println("Insert failed");
            }
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    static void userMenu() throws Exception {
        StackProfile stk = new StackProfile();
        stk.set(user_id);
        boolean flag = true;
        while (flag) {
            System.out.println("""
                                    User Menu
                    -----------------------------------------
                        1 --> Apply for job
                        2 --> View Your Application
                        3 --> View all Companies
                        4 --> Search Company
                        5 --> View your Followers
                        6 --> Add new Follwer
                        7 --> Unfollow User
                        8 --> View profile
                        9 --> Make Experties
                       10 --> Update Experties
                       11 --> View other user Experties
                       12 --> Logout
                    -----------------------------------------

                        """);
            String ch = sc.nextLine();
            switch (ch) {
                case "1":
                    applyForJob();
                    break;
                case "2":
                    viewYouApplication();

                    break;
                case "3":
                    viewAllCompanies();

                    break;
                case "4":
                    searchCompany();

                    break;
                case "5":
                    stk.display_YourFlo();

                    break;
                case "6":
                    stk.addNetwork(user_id);

                    break;
                case "7":
                    stk.delete(user_id);

                    break;
                case "8":
                    viewProfile();

                    break;
                case "9":
                    makeBio();

                    break;
                case "10":
                    updateBio();

                    break;
                case "11":
                    viewBio();
                    break;
                case "12":
                    System.out.println("Logout...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public static void userLogin(Connection con) throws SQLException {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter username: ");
            String username = scanner.next();
            System.out.print("Enter password: ");
            String password = scanner.next();
            String sql = "SELECT * FROM user WHERE user_username = ? AND user_password = ?";
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                System.out.println("LOGIN SUCCESS");
                System.out.println("WELCOME " + rs.getString("user_username"));
                user_id = rs.getInt("user_id");
                user_username = rs.getString("user_username");
                user_fullname = rs.getString("user_username");
                user_email = rs.getString("user_email");
                user_password = rs.getString("user_password");
                user_phone_number = rs.getString("user_phone_number");
                user_created_at = rs.getString("user_created_at");
                user_resume = rs.getClob("user_resume");
                String insert = "INSERT INTO login_history(user_id, user_username) VALUES(? ,? )";
                PreparedStatement pstmt1 = con.prepareStatement(insert);
                pstmt1.setInt(1, user_id);
                pstmt1.setString(2, user_username);
                pstmt1.executeUpdate();
                userMenu();
            } else {
                System.out.println("LOGIN FAILED");
                System.out.println("INVALID USERNAME OR PASSWORD");
            }
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    // Method to sign up the user
    private static void signUp(String username, String password, String name, String email, String phone_number,
            File resume) throws SQLException {
        String sql1 = "INSERT INTO user (user_username,user_fullname,user_password,user_email,user_phone_number,user_resume) VALUES (?,?,?,?,?,?)";
        try (PreparedStatement pstmt = dc.con.prepareStatement(sql1)) {
            pstmt.setString(1, username);
            pstmt.setString(2, name);
            pstmt.setString(3, password);
            pstmt.setString(4, email);
            pstmt.setString(5, phone_number);
            File f1 = resume;
            FileReader fr = new FileReader(f1);
            pstmt.setCharacterStream(6, fr, f1.length());
            int r = pstmt.executeUpdate();
            if (r > 0) {
                System.out.println("User account created successfully.");
            }
        } catch (Exception e) {

        }
    }

    public static void userSignUp() throws SQLException, IOException {
        Scanner scanner = new Scanner(System.in);

        String newName;
        do {
            System.out.print("Enter Your Name (alphabets only): ");
            newName = scanner.nextLine();
        } while (!isValidName(newName));

        String newUsername;
        System.out.print("Enter a new username: ");
        newUsername = scanner.next();

        String newPassword;
        do {
            System.out.print("Enter a new password (at least 8 characters, including a special character): ");
            newPassword = scanner.next();
        } while (!isValidPassword(newPassword));

        scanner.nextLine(); // Consume newline

        String newEmail;
        do {
            System.out.print("Enter Your Email (e.g., name@gmail.com): ");
            newEmail = scanner.next();
        } while (!isValidEmail(newEmail));

        String newPhNo;
        do {
            System.out.print("Enter Your Phone Number (10 digits): ");
            newPhNo = scanner.next();
        } while (!isValidPhoneNumber(newPhNo));
        File resume = createResume(newUsername);

        scanner.nextLine(); // Consume newline
        signUp(newUsername, newPassword, newName, newEmail, newPhNo, resume);
        System.out.println("Account created successfully. Please log in with your new credentials.");
    }

    // Validate Name: Should only contain alphabets and spaces
    private static boolean isValidName(String name) {
        String namePattern = "^[a-zA-Z\\s]+$";
        if (!name.matches(namePattern)) {
            System.out.println("Invalid name. It should only contain alphabets and spaces.");
            return false;
        }
        return true;
    }

    // Validate Password: At least 8 characters, 1 special character
    private static boolean isValidPassword(String password) {
        String passwordPattern = "^(?=.*[!@#$%^&*(),.?\":{}|<>]).{8,}$";
        if (!password.matches(passwordPattern)) {
            System.out.println(
                    "Invalid password. It must be at least 8 characters long and contain at least one special character.");
            return false;
        }
        return true;
    }

    // Validate Email: Must contain @ and domain
    private static boolean isValidEmail(String email) {
        String emailPattern = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
        if (!email.matches(emailPattern)) {
            System.out.println("Invalid email. It must be in the format name@domain.com.");
            return false;
        }
        return true;
    }

    // Validate Phone Number: Exactly 10 digits
    private static boolean isValidPhoneNumber(String phoneNumber) {
        String phonePattern = "^\\d{10}$";
        if (!phoneNumber.matches(phonePattern)) {
            System.out.println("Invalid phone number. It must be exactly 10 digits long.");
            return false;
        }
        return true;
    }
}
