/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DB;

import javax.swing.JOptionPane;

/**
 *
 * @author Elyse Dela Cruz
 */
public class tables {
    public static void main(String[] args){
        try{
        String userTable = "CREATE TABLE user(empID INT AUTO_INCREMENT PRIMARY KEY, fname VARCHAR(100), mi VARCHAR(100), lname VARCHAR(100),gender varchar(100), address VARCHAR(100), bdate DATE, office VARCHAR(100), phone_num VARCHAR(200), description VARCHAR(100))";       
        DBOperations.setDataOrDelete(userTable, "User Table Created Successfully");
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
        }
    }
}
