package DB;
import java.sql.*;
import javax.swing.JOptionPane;

public class ConnectionProvider {
    
    // The method used by your GUI to get an active connection for ADD/UPDATE/DELETE/LOAD
    public static Connection getCon() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Connection URL MUST specify the database name and use the correct passwordrrr
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ett", // <-- FINAL DATABASE NAME
                "root", 
                "P@ssword1704" // <-- YOUR ACTUAL MYSQL ROOT PASSWORD
            );
            return con;
        } catch (Exception e) {
            // This displays the connection error message (like "Access denied")
            System.err.println("Connection Failed in getCon(): " + e.getMessage());
            return null;
        }
    }
    
    // The main method for ONE-TIME database and table setup
    public static void main(String[] args){
        try{
            // Initial connection to create the database (MUST use the correct password)
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ett", 
                "root", 
                "P@ssword1704" // <-- MUST use your actual MySQL root password here
            );
            Statement st = con.createStatement();
            
            // 1. Create the correct database
            String createDB = "CREATE DATABASE IF NOT EXISTS employeedb"; 
            st.executeUpdate(createDB);
            
            // 2. Use the database
            String useDB = "USE employeedb"; 
            st.executeUpdate(useDB);
            
            // 3. Create the EMPLOYEE table (Crucial for your GUI)
            // Note: middle_initial is CHAR(1)
            String employeeTable = "CREATE TABLE IF NOT EXISTS employee (emp_id VARCHAR(20) PRIMARY KEY, first_name VARCHAR(50) NOT NULL, middle_initial CHAR(1), last_name VARCHAR(50) NOT NULL, phone VARCHAR(15) NOT NULL, birth_date DATE, address VARCHAR(200), office VARCHAR(50), gender VARCHAR(10))";
            st.executeUpdate(employeeTable);
            
            // 4. Create the user table 
            String userTable = "CREATE TABLE IF NOT EXISTS user(id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(200), email VARCHAR(200), mobileNumber VARCHAR(10), address VARCHAR(200), password VARCHAR(200), securityQuestion VARCHAR(200), answer VARCHAR(200), status VARCHAR(20))";
            st.executeUpdate(userTable);
            
            JOptionPane.showMessageDialog(null, "Database and Tables created successfully!");
            con.close();
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "DB Setup Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}