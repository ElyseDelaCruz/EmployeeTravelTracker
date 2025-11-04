package DB;

import UserInfo.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

public class UserBranch {

    // Assumed: public static List<User> getAllUsers(){...} is here

    public static void save(User user){
        // 1. Define the SQL query with placeholders (?) for values
        // Note: 'description' is excluded to match your UserInfo.User model
        String query = "INSERT INTO user(fname, mi, lname, gender, address, bdate, office, phone_num) VALUES('"+user.getFname()+"','"+user.getMi()+"','"+user.getLname()+"','"+user.getGender()+"','"+user.getOffice()+"','"+user.getAddress()+"','"+user.getBdate() +"','"+user.getPhone_num()+"') ";
                     
        
        // 2. Use try-with-resources for automatic cleanup of Connection and PreparedStatement
        try (Connection con = ConnectionProvider.getCon();
             PreparedStatement ps = con.prepareStatement(query)) {
            
            // CRITICAL CHECK: Check for failed connection
            if (con == null) {
                JOptionPane.showMessageDialog(null, "Connection failed during save.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 3. Set the values for the placeholders in order (1 to 8)
            ps.setString(1, user.getFname());
            ps.setString(2, user.getMi());
            ps.setString(3, user.getLname());
            ps.setString(4, user.getGender());
            ps.setString(5, user.getAddress());
            ps.setString(6, user.getBdate()); // Ensure format is YYYY-MM-DD
            ps.setString(7, user.getOffice());
            
            // Note: Since phone_num is INT in your User model, use setInt
            
            
            // 4. Execute the update
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "User Added Successfully!");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error saving user data: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}