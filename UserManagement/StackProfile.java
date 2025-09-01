package UserManagement;


import DataConnect1.DataConnect;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;




 class Profile  {
    
int User_id;
String User_name;
String User_skill;
String user_experince;

    
}
// Node class to represent each element in the stack
class Node {
   Profile data;
    Node next;

    public Node(Profile data) {
        this.data = data;
        this.next = null;
    }
}

// Stack class to implement stack operations using a linked list
class StackProfile {
    Scanner sc=new Scanner(System.in);
    DataConnect db;
    public Node top; 
    public StackProfile() throws Exception {
        this.top = null;
        db=new DataConnect();

    }

    public void set(int from_userid) throws SQLException{
        String select = "select to_userid from following where from_userid = ?";
       PreparedStatement pst=db.con.prepareStatement(select);
       pst.setInt(1, from_userid);
      ResultSet rst =pst.executeQuery();
       while (rst.next()) {
        int id =rst.getInt("to_userid");
        String set = "select * from Bio where user_id = "+id+" ";
        PreparedStatement pst1=db.con.prepareStatement(set);
       ResultSet rst1 =pst1.executeQuery();
       if(rst1.next()){
        Profile profile = new Profile();
        profile.User_id = id;
        profile.User_name = rst1.getString(2);
        profile.User_skill = rst1.getString(3);
        profile.user_experince = rst1.getString(4);
        push(profile);
       }else{
       // System.out.println("No user found");
       }
       }
    }

    public void addNetwork(int from_userid ) throws SQLException{
        display_AllProfilr();
        System.out.print("enter User ID to add in your network : ");
        int id=sc.nextInt();
        // int T_id=0;
        String select = "select * from following where from_userid = ? and to_userid = ?";
        PreparedStatement pst1=db.con.prepareStatement(select);
        pst1.setInt(1, from_userid);
        pst1.setInt(2, id);
        ResultSet rst=pst1.executeQuery();
        if(rst.next()){
            System.out.println("You are already Following this user");

        }else{
        String insert ="INSERT INTO following ( from_userid , to_userid , status ) VALUES (?,?,?) ";
        PreparedStatement pst=db.con.prepareStatement(insert);
        pst.setInt(1, from_userid);
        pst.setInt(2, id);
        pst.setString(3, "pending");
        pst.executeUpdate();

        String set = "select * from Bio where user_id = "+id+" ";
        PreparedStatement pst2=db.con.prepareStatement(set);
       ResultSet rst1 =pst2.executeQuery();
       if(rst1.next()){
        Profile profile = new Profile();
        profile.User_id = id;
        profile.User_name = rst1.getString(2);
        profile.User_skill = rst1.getString(3);
        profile.user_experince = rst1.getString(4);
        push(profile);
       }else{
       // System.out.println("No user found");
       }}
    
    }

    // Method to push an element onto the stack
    public void push(Profile data) {

        Node newNode = new Node(data); 
        if (top == null) {
            top = newNode; 
        } else {
            newNode.next = top; 
            top = newNode; 
        }

    }

    // Method to pop an element from the stack
    public void delete(int from_userid ) throws SQLException {

        display_YourFlo();
        System.out.print("enter User ID to delete from your network : ");
        int id=sc.nextInt();
        
        if (top == null) {
            System.out.println("You dont have any Follower ");
            return;
        }

        // If the node to be deleted is the top node
        if (top.data.User_id == id) {
            top = top.next;
            return;
        }

        Node current = top;
        Node previous = null;

        // Traverse the stack to find the node to delete
        while (current != null && current.data.User_id != id) {
            previous = current;
            current = current.next;
        }

        // If node not found
        if (current == null) {
            System.out.println("Profile not found ");
            return;
        }

        // Unlink the node from the stack
        previous.next = current.next;
        String update = "DELETE FROM following  WHERE from_userid = ? and to_userid = ?";
       PreparedStatement pst=db.con.prepareStatement(update);
       pst.setInt(1, from_userid);
       pst.setInt(2, id);
int rst=pst.executeUpdate();
if(rst>0){
    System.out.println("Deleted Successfully");
    }else{
        System.out.println("Not Deleted");
        }
    }




    // Method to display all elements in the stack
    public void display_YourFlo() {
        if (top==null) {
            System.out.println("You dont have any Follower ");
        } else {
            Node current = top;
            System.out.println("Your Followers : ");
            System.out.println();
            while (current != null) {
                System.out.println("--------------------------------------------");
                System.out.println("User ID : "+current.data.User_id + " ");
                System.out.println("User Full Name : "+current.data.User_name + " ");
                System.out.println("User skill : "+current.data.User_skill + " ");
                System.out.println("User experince : "+current.data.user_experince + " ");
                System.out.println("--------------------------------------------");
System.out.println();
                current = current.next;
            }
            System.out.println();
        }
    }
    public void display_AllProfilr() throws SQLException {
        String select = "select to_userid from following where from_userid = ?";
        String set = "select * from Bio ";
        PreparedStatement pst1=db.con.prepareStatement(set);
       ResultSet rst1 =pst1.executeQuery();
       while (rst1.next()) {
        System.out.println("--------------------------------------------");
        System.out.println("User ID : "+rst1.getInt(1));
        System.out.println("User Full Name : "+rst1.getString(2));
        System.out.println("User skill : "+rst1.getString(3));
        System.out.println("User experince : "+rst1.getString(4));
        System.out.println("--------------------------------------------");
System.out.println();
        
       }
    
    }


   
}