package DB;
import javax.swing.JOptionPane;
import java.sql.*;

public class DBOperations {
    
    // ✅ SECURE Method - Use PreparedStatement to prevent SQL Injection
    public static void setDataOrDeleteSecure(String sql, Object[] params, String successMsg) {
        Connection con = null;
        PreparedStatement pst = null;
        try {
            con = ConnectionProvider.getCon();
            if (con == null) throw new SQLException("Connection failed. Check server status or credentials.");
            pst = con.prepareStatement(sql);
            
            // Set parameters based on the array
            for (int i = 0; i < params.length; i++) {
                pst.setObject(i + 1, params[i]); 
            }
            
            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0 && !successMsg.equals("")) {
                JOptionPane.showMessageDialog(null, successMsg, "Success", JOptionPane.INFORMATION_MESSAGE);
            } else if (rowsAffected == 0 && successMsg.toLowerCase().contains("delete")) {
                JOptionPane.showMessageDialog(null, "No record found to delete/update.", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        } 
        catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage(), "SQL Error", JOptionPane.ERROR_MESSAGE);
        } 
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "An unexpected error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } 
        finally {
            try { if (pst != null) pst.close(); } catch (SQLException e) { /* ignored */ }
            try { if (con != null) con.close(); } catch (SQLException e) { /* ignored */ }
        }
    }
    
    // ⚠️ DEPRECATED Method (For simple operations like CREATE TABLE)
    // Use setDataOrDeleteSecure for INSERT, UPDATE, DELETE with user input
    @Deprecated
    public static void setDataOrDelete(String query, String msg) {
        Connection con = null;
        Statement st = null;
        try {
            con = ConnectionProvider.getCon();
            if (con == null) throw new SQLException("Connection failed.");
            st = con.createStatement();
            st.executeUpdate(query);
            
            if(!msg.equals("")) {
                JOptionPane.showMessageDialog(null, msg);
            }
        } 
        catch(Exception e) {
            JOptionPane.showMessageDialog(null, e, "Database Error", JOptionPane.ERROR_MESSAGE);
        }
        finally {
            try { if (st != null) st.close(); } catch (SQLException e) { /* ignored */ }
            try { if (con != null) con.close(); } catch (SQLException e) { /* ignored */ }
        }
    }
    
    // ⚠️ WARNING: Caller MUST close ResultSet, Statement, and Connection
    public static ResultSet getData(String query) {
        Connection con = null;
        Statement st = null;
        try {
            con = ConnectionProvider.getCon();
            if (con == null) throw new SQLException("Connection failed.");
            st = con.createStatement();
            return st.executeQuery(query);
        } 
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Data retrieval error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            try { if (st != null) st.close(); } catch (SQLException se) { /* ignored */ }
            try { if (con != null) con.close(); } catch (SQLException se) { /* ignored */ }
            return null;
        }
    }
    
    // ✅ BETTER: Secure SELECT with PreparedStatement
    public static ResultSet getDataSecure(String sql, Object[] params) {
        Connection con = null;
        PreparedStatement pst = null;
        try {
            con = ConnectionProvider.getCon();
            if (con == null) throw new SQLException("Connection failed.");
            pst = con.prepareStatement(sql);
            
            if (params != null) {
                for (int i = 0; i < params.length; i++) {
                    pst.setObject(i + 1, params[i]);
                }
            }
            
            return pst.executeQuery();
        } 
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Data retrieval error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            try { if (pst != null) pst.close(); } catch (SQLException se) { /* ignored */ }
            try { if (con != null) con.close(); } catch (SQLException se) { /* ignored */ }
            return null;
        }
    }
}