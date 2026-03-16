package trainer;

import member.*;
import admin.*;
import config.ButtonDesign;
import config.Session;
import config.TableDesign;
import config.Transactions;
import config.config;
import java.awt.Color;
import java.awt.Cursor;
import elitegym.login;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.RowFilter;

public class trainerTransaction extends javax.swing.JFrame {
   
    private TableRowSorter<javax.swing.table.DefaultTableModel> sorter;
    
    public trainerTransaction(){
        Session session = Session.getInstance();
        if (!Session.getInstance().isLoggedIn()) {
        new login().setVisible(true);
        this.dispose();
        return;
    }
         

        initComponents();
        
        JButton[] buttons = { jButton1, jButton2, jButton3, jButton4 };
        ButtonDesign.applyToAll(buttons);
        
       
        // ---------------- Apply table styles ----------------
        TableDesign.applyModernStyle(TrainerTransaction);

        // Load trainer transactions
        Transactions tr = new Transactions();
        int trainerId = session.getUserId();
        tr.loadTrainerTransactions(trainerId, TrainerTransaction);

        // Apply status colors AFTER model is loaded
        TableDesign.statusColorByName(TrainerTransaction, "Status");
        
        sorter = new TableRowSorter<>((javax.swing.table.DefaultTableModel) TrainerTransaction.getModel());
        TrainerTransaction.setRowSorter(sorter);
        
        transactionsSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { filterTable(); }
            @Override
            public void removeUpdate(DocumentEvent e) { filterTable(); }
            @Override
            public void changedUpdate(DocumentEvent e) { filterTable(); }

            
        });
        
        nav1.setOpaque(true);
        nav2.setOpaque(true);
        logout.setOpaque(true);
        logout.setOpaque(true);
 
        nav1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nav2.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        nav4.setBackground(new java.awt.Color(255, 249, 196)); // Light Yellow
        jLabel6.setForeground(java.awt.Color.BLACK); // Dark text for contrast
    }
    
    
    private void filterTable() {
                String text = transactionsSearch.getText().trim();
                if(text.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(javax.swing.RowFilter.regexFilter("(?i)" + text));
                }
            }
    
   private void printReceipt(int modelRow) {
   DefaultTableModel model = (DefaultTableModel) TrainerTransaction.getModel();

    // Data Retrieval
    String id      = String.valueOf(model.getValueAt(modelRow, 0));
    String member  = String.valueOf(model.getValueAt(modelRow, 1));
    String service = String.valueOf(model.getValueAt(modelRow, 2));
    String amount  = String.valueOf(model.getValueAt(modelRow, 3));
    String date    = String.valueOf(model.getValueAt(modelRow, 5));
    String method  = String.valueOf(model.getValueAt(modelRow, 6));
    String ref     = String.valueOf(model.getValueAt(modelRow, 7));
    String trainer = Session.getInstance().getFullName();

    java.awt.print.PrinterJob job = java.awt.print.PrinterJob.getPrinterJob();
    job.setPrintable(new java.awt.print.Printable() {
        @Override
        public int print(java.awt.Graphics graphics, java.awt.print.PageFormat pageFormat, int pageIndex) {
            if (pageIndex > 0) return NO_SUCH_PAGE;

            java.awt.Graphics2D g2d = (java.awt.Graphics2D) graphics;
            g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 9));

            int y = 20; // Starting Y position

            // 1. DRAW IMAGE FROM PACKAGE
            try {
                // Change "/images/dashBlogo.png" to your actual logo path
                java.net.URL imgURL = getClass().getResource("/images/PrinterLogo2.png");
                if (imgURL != null) {
                    java.awt.Image logo = new javax.swing.ImageIcon(imgURL).getImage();
                    // Draw logo (centered roughly at x=30, width=100, height=50)
                    g2d.drawImage(logo, 50, y, 80, 50, null);
                    y += 60; // Move down after image
                }
            } catch (Exception e) {
                System.out.println("Logo not found: " + e.getMessage());
            }

            // 2. DRAW TEXT
           
            g2d.drawString("       Trainer Verified Receipt", 10, y); y += 15;
            g2d.drawString("======================================", 10, y); y += 15;
                           
            g2d.drawString(String.format("%-12s : %s", "Ref ID", id), 10, y); y += 15;
            g2d.drawString(String.format("%-12s : %s", "Date", date), 10, y); y += 15;
            g2d.drawString(String.format("%-12s : %s", "Member", member), 10, y); y += 15;
            g2d.drawString(String.format("%-12s : %s", "Service", service), 10, y); y += 15;
            g2d.drawString(String.format("%-12s : %s", "Method", method), 10, y); y += 15;
            g2d.drawString(String.format("%-12s : %s", "Pay Ref", ref), 10, y); y += 15;
            g2d.drawString(String.format("%-12s : %s", "Amount", "P " + amount), 10, y); y += 20;
            g2d.drawString("--------------------------------------", 10, y); y += 15;
            g2d.drawString(String.format("%-12s : %s", "Verified By", trainer), 10, y); y += 15;
            g2d.drawString("STATUS       : PAID", 10, y); y += 25;
            g2d.drawString(" Thank you for training with us!", 10, y);

            return PAGE_EXISTS;
        }
    });

    try {
        // Hides dialog for that "thermal printer" feel
        job.print();
    } catch (java.awt.print.PrinterException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Print Error: " + e.getMessage());
    }
}
    
   
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        nav1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        nav2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        nav3 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        nav4 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        logout = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        nav5 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TrainerTransaction = new javax.swing.JTable();
        transactionsSearch = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(30, 30, 30));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        nav1.setBackground(new java.awt.Color(30, 30, 30));
        nav1.setForeground(new java.awt.Color(255, 255, 255));
        nav1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nav1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nav1MouseExited(evt);
            }
        });
        nav1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Dashboard");
        nav1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jPanel2.add(nav1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 170, 170, 40));

        nav2.setBackground(new java.awt.Color(30, 30, 30));
        nav2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nav2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nav2MouseExited(evt);
            }
        });
        nav2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Client Request");
        nav2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jPanel2.add(nav2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 310, 170, 40));

        nav3.setBackground(new java.awt.Color(30, 30, 30));
        nav3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nav3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nav3MouseExited(evt);
            }
        });
        nav3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Service Manager");
        nav3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jPanel2.add(nav3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 240, 170, 40));

        nav4.setBackground(new java.awt.Color(30, 30, 30));
        nav4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav4MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nav4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nav4MouseExited(evt);
            }
        });
        nav4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Transactions");
        nav4.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jPanel2.add(nav4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 380, 170, 40));

        logout.setBackground(new java.awt.Color(255, 255, 255));
        logout.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        logout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logoutMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logoutMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                logoutMouseExited(evt);
            }
        });
        logout.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setText("Logout");
        logout.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, -1, -1));

        jPanel2.add(logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 630, 190, 50));

        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Dashboard.png"))); // NOI18N
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 163, 50, 50));

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Services.png"))); // NOI18N
        jPanel2.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 230, 50, 50));

        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/dashBlogo.png"))); // NOI18N
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(-90, 30, 280, 150));

        nav5.setBackground(new java.awt.Color(30, 30, 30));
        nav5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav5MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nav5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nav5MouseExited(evt);
            }
        });
        nav5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Profile");
        nav5.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jPanel2.add(nav5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 450, 170, 40));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Proofile.png"))); // NOI18N
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 443, 50, 50));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Transaction.png"))); // NOI18N
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(9, 375, 50, 50));

        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/ClientRequest.png"))); // NOI18N
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, 50, 50));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 230, 700));

        jPanel1.setBackground(new java.awt.Color(255, 235, 150));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel13.setText("My Transaction");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 300, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 10, 940, 60));

        jPanel3.setBackground(new java.awt.Color(255, 235, 150));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setText("Confirm Payment");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 30, -1, -1));

        jButton2.setText("Decline Payment");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 30, -1, -1));

        jButton3.setText("View Details");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 30, -1, -1));

        jButton4.setText("Refresh");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        TrainerTransaction.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(TrainerTransaction);

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 920, 490));
        jPanel3.add(transactionsSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 36, 230, 30));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/search.png"))); // NOI18N
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(673, 41, -1, 20));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 80, 940, 590));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void nav2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav2MouseEntered
        nav2.setBackground(new Color (255, 249, 196));
    }//GEN-LAST:event_nav2MouseEntered

    private void logoutMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseExited
        logout.setBackground(new Color (240, 240, 240));
    }//GEN-LAST:event_logoutMouseExited

    private void nav2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav2MouseExited
        nav2.setBackground(new Color(30,30,30));
    }//GEN-LAST:event_nav2MouseExited

    private void logoutMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseEntered
        logout.setBackground(new Color(255, 0, 0));
    }//GEN-LAST:event_logoutMouseEntered

    private void logoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseClicked
        int response = javax.swing.JOptionPane.showConfirmDialog(
            this, 
            "Are you sure you want to log out?", 
            "Confirm Logout", 
            javax.swing.JOptionPane.YES_NO_OPTION, 
            javax.swing.JOptionPane.QUESTION_MESSAGE
        );

        // 2. If the user clicked "Yes", proceed with logout
        if (response == javax.swing.JOptionPane.YES_OPTION) {
            Session.getInstance().clearSession();
            login lan = new login();
            lan.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_logoutMouseClicked

    private void nav1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav1MouseExited
        nav1.setBackground(new Color(30,30,30));
    }//GEN-LAST:event_nav1MouseExited

    private void nav1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav1MouseEntered
        nav1.setBackground(new Color (255, 249, 196));
    }//GEN-LAST:event_nav1MouseEntered

    private void nav1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav1MouseClicked
        
        trainerDashB das = new trainerDashB();
        das.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_nav1MouseClicked

    private void nav2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav2MouseClicked
        
        trainerClientRequest pro = new trainerClientRequest();
        pro.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_nav2MouseClicked

    private void nav3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav3MouseClicked
        
        trainerServices ser = new trainerServices();
        ser.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_nav3MouseClicked
 
    private void nav3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav3MouseEntered
       nav3.setBackground(new Color (255, 249, 196));    }//GEN-LAST:event_nav3MouseEntered

    private void nav3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav3MouseExited
       nav3.setBackground(new Color(30,30,30));
    }//GEN-LAST:event_nav3MouseExited

    private void nav4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav4MouseClicked
       
    }//GEN-LAST:event_nav4MouseClicked

    private void nav4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav4MouseEntered
        nav4.setBackground(new Color (255, 249, 196));
    }//GEN-LAST:event_nav4MouseEntered

    private void nav4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav4MouseExited
        
    }//GEN-LAST:event_nav4MouseExited

    private void nav5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav5MouseClicked
        trainerProfile pro = new trainerProfile();
        pro.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_nav5MouseClicked

    private void nav5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav5MouseEntered
        nav5.setBackground(new Color (255, 249, 196));
    }//GEN-LAST:event_nav5MouseEntered

    private void nav5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nav5MouseExited
        nav5.setBackground(new Color(30,30,30));
    }//GEN-LAST:event_nav5MouseExited

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int row = TrainerTransaction.getSelectedRow();

    // 1. Selection Validation
    if(row == -1){
        javax.swing.JOptionPane.showMessageDialog(this, "Select a transaction first!");
        return;
    }

    // 2. Index Safety (Convert view index to model index for search/sort compatibility)
    int modelRow = TrainerTransaction.convertRowIndexToModel(row);
    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) TrainerTransaction.getModel();

    String currentStatus = model.getValueAt(modelRow, 4).toString();
    int transactionId = Integer.parseInt(model.getValueAt(modelRow, 0).toString());

    // 3. Status Validation
    // Only "Payment Verification" is allowed to proceed
    if(!currentStatus.equalsIgnoreCase("Payment Verification")) {
        String message;
        switch(currentStatus.toLowerCase()) {
            case "approved":
                message = "This transaction is already approved!";
                break;
            case "declined":
                message = "This transaction was already declined!";
                break;
            case "pending payment":
                message = "The member has not submitted payment details yet.";
                break;
            default:
                message = "Transactions with status '" + currentStatus + "' cannot be confirmed.";
                break;
        }
        javax.swing.JOptionPane.showMessageDialog(this, message);
        return; // Stop execution here
    }

    // 4. Confirmation and Action
    int confirm = javax.swing.JOptionPane.showConfirmDialog(
            this,
            "Confirm this payment and print receipt?",
            "Verify Transaction",
            javax.swing.JOptionPane.YES_NO_OPTION
    );

    if(confirm == javax.swing.JOptionPane.YES_OPTION){
        Transactions tr = new Transactions();
        int trainerId = Session.getInstance().getUserId();

        if(tr.updateTransactionStatus(transactionId, "Approved")){
            // Print the receipt using the data from the modelRow
            printReceipt(modelRow); 
            
            // Refresh the UI
            tr.loadTrainerTransactions(trainerId, TrainerTransaction);
            TableDesign.statusColorByName(TrainerTransaction, "Status");
            
            javax.swing.JOptionPane.showMessageDialog(this, "Payment Approved Successfully!");
        }
    }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        
        Transactions tr = new Transactions();
        int trainerId = Session.getInstance().getUserId();
        tr.loadTrainerTransactions(trainerId, TrainerTransaction);
        TableDesign.statusColorByName(TrainerTransaction, "Status");
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        
      int row = TrainerTransaction.getSelectedRow();

    // 1. Selection Validation
    if(row == -1){
        javax.swing.JOptionPane.showMessageDialog(this, "Select a transaction first!");
        return;
    }

    // 2. Index Safety (Convert view index to model index for search/sort compatibility)
    int modelRow = TrainerTransaction.convertRowIndexToModel(row);
    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) TrainerTransaction.getModel();

    String currentStatus = model.getValueAt(modelRow, 4).toString();
    int transactionId = Integer.parseInt(model.getValueAt(modelRow, 0).toString());

    // 3. Status Validation (Only "Payment Verification" can be declined)
    if(!currentStatus.equalsIgnoreCase("Payment Verification")) {
        String message;
        switch(currentStatus.toLowerCase()) {
            case "approved":
                message = "Cannot decline: This transaction has already been approved!";
                break;
            case "declined":
                message = "This transaction is already declined!";
                break;
            case "pending payment":
                message = "Cannot decline: Member has not submitted payment details yet.";
                break;
            default:
                message = "Transactions with status '" + currentStatus + "' cannot be declined.";
                break;
        }
        javax.swing.JOptionPane.showMessageDialog(this, message);
        return; // Stop execution
    }

    // 4. Confirmation for Declining
    int confirm = javax.swing.JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to decline this payment?\nThis action cannot be undone.",
            "Confirm Decline",
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.WARNING_MESSAGE
    );

    if(confirm == javax.swing.JOptionPane.YES_OPTION){
        Transactions tr = new Transactions();
        int trainerId = Session.getInstance().getUserId();

        if(tr.updateTransactionStatus(transactionId, "Declined")){
            // 5. Refresh UI
            tr.loadTrainerTransactions(trainerId, TrainerTransaction);
            TableDesign.statusColorByName(TrainerTransaction, "Status");
            
            javax.swing.JOptionPane.showMessageDialog(this, "Payment has been successfully declined.");
        }
    }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        
    int row = TrainerTransaction.getSelectedRow();

    if(row == -1){
        javax.swing.JOptionPane.showMessageDialog(this, "Please select a transaction first!");
        return;
    }

    // Convert view index to model index (essential for sorted/filtered tables)
    int modelRow = TrainerTransaction.convertRowIndexToModel(row);
    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) TrainerTransaction.getModel();

    // 1. Pull data with basic null-safety using String.valueOf()
    String id       = String.valueOf(model.getValueAt(modelRow, 0));
    String member   = String.valueOf(model.getValueAt(modelRow, 1));
    String service  = String.valueOf(model.getValueAt(modelRow, 2));
    String amount   = String.valueOf(model.getValueAt(modelRow, 3));
    String status   = String.valueOf(model.getValueAt(modelRow, 4));
    String dateTime = String.valueOf(model.getValueAt(modelRow, 5));

    // 2. Advanced null-safety for Payment Method and Reference Number
    Object methodObj = model.getValueAt(modelRow, 6);
    String method = (methodObj == null || methodObj.toString().trim().isEmpty()) 
                    ? "<i style='color:gray;'>Not Submitted</i>" 
                    : methodObj.toString();

    Object refObj = model.getValueAt(modelRow, 7);
    String refNum = (refObj == null || refObj.toString().trim().isEmpty()) 
                    ? "<i style='color:gray;'>Pending</i>" 
                    : refObj.toString();
    
    // 3. Separate date and time for cleaner display
    String date = "N/A", time = "";
    if (dateTime != null && dateTime.contains(" ")) {
        String[] parts = dateTime.split(" ");
        date = parts[0];
        time = parts.length > 1 ? parts[1] : "";
    } else if (dateTime != null) {
        date = dateTime;
    }

    // 4. Status color logic
    String statusColor;
    String cleanStatus = status.toLowerCase();
    if (cleanStatus.contains("approved")) statusColor = "#2E7D32"; // Green
    else if (cleanStatus.contains("declined")) statusColor = "#C62828"; // Red
    else if (cleanStatus.contains("verification")) statusColor = "#EF6C00"; // Orange
    else statusColor = "#757575"; // Gray

    // 5. Construct the HTML Message
    String message =
        "<html>"
        + "<div style='width:320px;padding:15px; font-family: sans-serif;'>"
        + "<h2 style='text-align:center;color:#2E7D32;'>🏋 EliteGym</h2>"
        + "<h3 style='text-align:center;margin-top:0;'>Transaction Details</h3>"
        + "<hr>"
        + "<table style='font-size:12px; border-spacing: 0 5px; width: 100%;'>"
        + "<tr><td style='width:100px;'><b>Ref ID:</b></td><td>" + id + "</td></tr>"
        + "<tr><td><b>Member:</b></td><td>" + member + "</td></tr>"
        + "<tr><td><b>Service:</b></td><td>" + service + "</td></tr>"
        + "<tr><td><b>Method:</b></td><td>" + method + "</td></tr>"
        + "<tr><td><b>Pay Ref:</b></td><td>" + refNum + "</td></tr>"
        + "<tr><td><b>Amount:</b></td><td>₱ " + amount + "</td></tr>"
        + "<tr><td><b>Date:</b></td><td>" + date + "</td></tr>"
        + "<tr><td><b>Time:</b></td><td>" + time + "</td></tr>"
        + "<tr><td><b>Status:</b></td>"
        + "<td><span style='color:"+statusColor+";font-weight:bold;'>"+status.toUpperCase()+"</span></td></tr>"
        + "</table>"
        + "<br><hr>"
        + "<p style='text-align:center;font-size:9px;color:gray;'>EliteGym Management System - Trainer Portal</p>"
        + "</div>"
        + "</html>";

    // 6. Display the Dialog
    javax.swing.JOptionPane.showMessageDialog(
        this,
        message,
        "Transaction Details",
        javax.swing.JOptionPane.PLAIN_MESSAGE
    );
    }//GEN-LAST:event_jButton3ActionPerformed

    
    public static void main(String args[]) {
        
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(trainerTransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(trainerTransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(trainerTransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(trainerTransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new trainerTransaction().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TrainerTransaction;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel logout;
    private javax.swing.JPanel nav1;
    private javax.swing.JPanel nav2;
    private javax.swing.JPanel nav3;
    private javax.swing.JPanel nav4;
    private javax.swing.JPanel nav5;
    private javax.swing.JTextField transactionsSearch;
    // End of variables declaration//GEN-END:variables
}
