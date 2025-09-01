package DataConnect1; 

import java.sql.Connection;
import java.sql.DriverManager;
public class DataConnect {
    String driverName="com.mysql.cj.jdbc.Driver";
    String dbURL="jdbc:mysql://localhost:3306/careerlink";
    String dbUser="root";
    String dbPass="";
    public Connection con;

    public DataConnect()throws Exception{
        Class.forName(driverName);
        con=DriverManager.getConnection(dbURL, dbUser, dbPass);
        if (con!=null) {
        } else {
            System.out.println("Connection fail");
        }
    }

    
}