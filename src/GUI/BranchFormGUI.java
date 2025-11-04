package GUI;

import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import DB.ConnectionProvider;
import DB.DBOperations;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.JFileChooser;
import java.io.File;                 // for File
import java.io.FileWriter;           // for FileWriter
import java.io.PrintWriter;          // for writing text files
import java.text.SimpleDateFormat;   // for formatting timestamp
import java.util.Date;               // for java.util.Date
import java.sql.*;                   // for Connection, Statement, ResultSet, etc.
import javax.swing.*;                // for JFileChooser, JOptionPane




/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Elyse Dela Cruz
 */
public class BranchFormGUI extends javax.swing.JFrame {
    public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new BranchFormGUI().setVisible(true);
        }
    });
}

    
     public BranchFormGUI() {
      initComponents();
      loadBranchData(); 
    DefaultTableCellRenderer leftAlign = new DefaultTableCellRenderer();
    leftAlign.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

for (int i = 0; i < tblBranch.getColumnCount(); i++) {
    tblBranch.getColumnModel().getColumn(i).setCellRenderer(leftAlign);
}

tblBranch.setRowHeight(25);
tblBranch.setShowGrid(true);
tblBranch.setGridColor(new java.awt.Color(220, 220, 220));
tblBranch.getTableHeader().setReorderingAllowed(false);
tblBranch.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);

   
     }
private void loadBranchData() {
    DefaultTableModel model = (DefaultTableModel) tblBranch.getModel();
    model.setRowCount(0); 

    try (Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/ett", "root", "P@ssword1704");
         Statement stmt = con.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM branch")) {

        while (rs.next()) {
            String id = rs.getString("branch_id");
            String name = rs.getString("branch_name");
            String location = rs.getString("location");
            model.addRow(new Object[]{id, name, location});
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error loading branch data: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
    }
}



       private void clearFields() {
        txtBranchID.setText("");
        txtBranchName.setText("");
        txtLocation.setText("");
        txtDescription.setText("");
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnADD = new javax.swing.JButton();
        btnUPDATE = new javax.swing.JButton();
        btnDELETE = new javax.swing.JButton();
        txtBranchID = new javax.swing.JTextField();
        txtBranchName = new javax.swing.JTextField();
        txtLocation = new javax.swing.JTextField();
        txtDescription = new javax.swing.JTextField();
        btnEXPORT = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblBranch = new javax.swing.JTable();
        EmpInfoTab = new javax.swing.JButton();
        BranchInfoTab = new javax.swing.JButton();
        TravelTrackerTab = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(102, 82, 250));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel2.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jLabel2.setText("Branch ID:");

        jLabel3.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jLabel3.setText("Branch Name:");

        jLabel4.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jLabel4.setText("Location:");

        jLabel5.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jLabel5.setText("Description:");

        btnADD.setText("ADD");
        btnADD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnADDActionPerformed(evt);
            }
        });

        btnUPDATE.setText("UPDATE");
        btnUPDATE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUPDATEActionPerformed(evt);
            }
        });

        btnDELETE.setText("DELETE");
        btnDELETE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDELETEActionPerformed(evt);
            }
        });

        txtBranchID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBranchIDActionPerformed(evt);
            }
        });

        txtBranchName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBranchNameActionPerformed(evt);
            }
        });

        txtLocation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtLocationActionPerformed(evt);
            }
        });

        txtDescription.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDescriptionActionPerformed(evt);
            }
        });

        btnEXPORT.setText("EXPORT");
        btnEXPORT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEXPORTActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtDescription)
                    .addComponent(txtBranchName)
                    .addComponent(txtLocation)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnADD)
                        .addGap(18, 18, 18)
                        .addComponent(btnUPDATE)
                        .addGap(18, 18, 18)
                        .addComponent(btnDELETE)
                        .addGap(30, 30, 30)
                        .addComponent(btnEXPORT)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(txtBranchID))
                .addGap(43, 43, 43))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtBranchID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtBranchName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnADD)
                    .addComponent(btnUPDATE)
                    .addComponent(btnDELETE)
                    .addComponent(btnEXPORT))
                .addGap(22, 22, 22))
        );

        jLabel1.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        jLabel1.setText("BRANCH INFORMATION");

        tblBranch.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Branch ID", "Branch Name", "Location"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblBranch);

        EmpInfoTab.setText("EmployeeInfo");
        EmpInfoTab.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EmpInfoTabActionPerformed(evt);
            }
        });

        BranchInfoTab.setText("BranchInfo");

        TravelTrackerTab.setText("TravelTracker");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane2)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(205, 205, 205)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(147, 147, 147)
                        .addComponent(EmpInfoTab)
                        .addGap(64, 64, 64)
                        .addComponent(BranchInfoTab)
                        .addGap(58, 58, 58)
                        .addComponent(TravelTrackerTab)))
                .addContainerGap(175, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BranchInfoTab)
                    .addComponent(TravelTrackerTab)
                    .addComponent(EmpInfoTab))
                .addContainerGap(221, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 740, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtBranchIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBranchIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBranchIDActionPerformed

    private void txtBranchNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBranchNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBranchNameActionPerformed

    private void txtLocationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLocationActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLocationActionPerformed

    private void txtDescriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDescriptionActionPerformed
        
    }//GEN-LAST:event_txtDescriptionActionPerformed

    private void btnADDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnADDActionPerformed
String id = txtBranchID.getText().trim();
    String name = txtBranchName.getText().trim();
    String location = txtLocation.getText().trim();

    if (id.isEmpty() || name.isEmpty() || location.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Please fill in all fields before adding a branch.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    try (Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/ett", "root", "P@ssword1704");
         PreparedStatement pst = conn.prepareStatement(
                 "INSERT INTO branch (branch_id, branch_name, location) VALUES (?, ?, ?)")) {

       
        pst.setString(1, id);
        pst.setString(2, name);
        pst.setString(3, location);


        int rows = pst.executeUpdate();
        if (rows > 0) {
            JOptionPane.showMessageDialog(this,
                    "Branch added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            loadBranchData();

            txtBranchID.setText("");
            txtBranchName.setText("");
            txtLocation.setText("");
        }

    } catch (SQLIntegrityConstraintViolationException ex) {
        JOptionPane.showMessageDialog(this,
                "Branch ID already exists. Please use a unique ID.",
                "Duplicate ID",
                JOptionPane.ERROR_MESSAGE);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Error saving data: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnADDActionPerformed

    private void btnUPDATEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUPDATEActionPerformed
     
  String id = txtBranchID.getText();
    String name = txtBranchName.getText();
    String location = txtLocation.getText();

    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/ett", "root", "P@ssword1704");
        String sql = "UPDATE branch SET branch_name = ?, location = ? WHERE branch_id = ?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, name);
        pst.setString(2, location);
        pst.setString(3, id);
        int rows = pst.executeUpdate();
        
         loadBranchData();

        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Branch updated successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Branch ID not found.");
        }

        conn.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }

    }//GEN-LAST:event_btnUPDATEActionPerformed

    private void btnDELETEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDELETEActionPerformed
        // TODO add your handling code here:
        String id = txtBranchID.getText();

    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/ett", "root", "P@ssword1704");
        String sql = "DELETE FROM branch WHERE branch_id = ?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, id);
        int rows = pst.executeUpdate();
        
        loadBranchData();

        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Branch deleted successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Branch ID not found.");
        }

        conn.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_btnDELETEActionPerformed

    private void EmpInfoTabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EmpInfoTabActionPerformed
        // TODO add your handling code here:
         EmployeeInformationGUI empInfo = new EmployeeInformationGUI();
    empInfo.setVisible(true);
    this.setVisible(false);  
    }//GEN-LAST:event_EmpInfoTabActionPerformed

    private void btnEXPORTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEXPORTActionPerformed
        // TODO add your handling code here:
     JFileChooser chooser = new JFileChooser();
    chooser.setDialogTitle("Save CSV File");
    
    String timestamp = new SimpleDateFormat("yyyy-MM-dd_HHmmss").format(new Date());
    chooser.setSelectedFile(new File("branch_export_" + timestamp + ".csv"));
    
    int userSelection = chooser.showSaveDialog(this);
    
    if (userSelection == JFileChooser.APPROVE_OPTION) {
        File fileToSave = chooser.getSelectedFile();
        String filePath = fileToSave.getAbsolutePath();
        
        if (fileToSave.exists()) {
            int overwrite = JOptionPane.showConfirmDialog(
                this,
                "File already exists. Do you want to overwrite it?",
                "Confirm Overwrite",
                JOptionPane.YES_NO_OPTION
            );
            if (overwrite != JOptionPane.YES_OPTION) {
                return;
            }
        }
        
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;
        PrintWriter pw = null;
        
        try {
            con = ConnectionProvider.getCon(); 
            stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT * FROM branch");
            pw = new PrintWriter(new FileWriter(filePath));
            
            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();
            
            
            for (int i = 1; i <= columnCount; i++) {
                pw.print(meta.getColumnName(i));
                if (i < columnCount) pw.print(",");
            }
            pw.println();
            
            // Writes data
            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    String value = rs.getString(i);
                    if (value != null) {
                        value = value.replace("\"", "\"\"");
                    } else {
                        value = "";
                    }
                    pw.print("\"" + value + "\"");
                    if (i < columnCount) pw.print(",");
                }
                pw.println();
            }
            
            JOptionPane.showMessageDialog(this, "Data exported successfully to:\n" + filePath);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        } finally {
            try { if (pw != null) pw.close(); } catch (Exception e) {}
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (stmt != null) stmt.close(); } catch (SQLException e) {}
            try { if (con != null) con.close(); } catch (SQLException e) {}
        }
    }
    }//GEN-LAST:event_btnEXPORTActionPerformed
 
    /**
     * @param args the command line arguments
     */
  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BranchInfoTab;
    private javax.swing.JButton EmpInfoTab;
    private javax.swing.JButton TravelTrackerTab;
    private javax.swing.JButton btnADD;
    private javax.swing.JButton btnDELETE;
    private javax.swing.JButton btnEXPORT;
    private javax.swing.JButton btnUPDATE;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tblBranch;
    private javax.swing.JTextField txtBranchID;
    private javax.swing.JTextField txtBranchName;
    private javax.swing.JTextField txtDescription;
    private javax.swing.JTextField txtLocation;
    // End of variables declaration//GEN-END:variables
}
