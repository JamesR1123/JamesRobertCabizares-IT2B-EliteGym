
package forgotPassword;


public class profileChangePass extends javax.swing.JFrame {

    
    public profileChangePass() {
        initComponents();
        
        oldPassword.setEchoChar('*');
        newPassword.setEchoChar('*');
        confirmPassword.setEchoChar('*');

        // Show eye visible first
        showOld.setVisible(true);
        hideOld.setVisible(false);

        showNew.setVisible(true);
        hideNew.setVisible(false);
        
        showConfirm.setVisible(true);
        hideConfirm.setVisible(false);

       
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        showOld = new javax.swing.JLabel();
        hideOld = new javax.swing.JLabel();
        showNew = new javax.swing.JLabel();
        hideNew = new javax.swing.JLabel();
        showConfirm = new javax.swing.JLabel();
        hideConfirm = new javax.swing.JLabel();
        confirmPassword = new javax.swing.JPasswordField();
        oldPassword = new javax.swing.JPasswordField();
        newPassword = new javax.swing.JPasswordField();
        jButton1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 235, 150));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(30, 30, 30));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Enter Confirm Password");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 310, 190, 20));

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Enter Old Password");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 120, 150, 20));

        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Enter New Password");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 230, 150, 20));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Change Password");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 20, 280, 50));

        showOld.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        showOld.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye-gray.png"))); // NOI18N
        showOld.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                showOldMouseClicked(evt);
            }
        });
        jPanel2.add(showOld, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 140, 50, 40));

        hideOld.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        hideOld.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/blind-gray.png"))); // NOI18N
        hideOld.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                hideOldMouseClicked(evt);
            }
        });
        jPanel2.add(hideOld, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 140, 50, 40));

        showNew.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        showNew.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye-gray.png"))); // NOI18N
        showNew.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                showNewMouseClicked(evt);
            }
        });
        jPanel2.add(showNew, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 250, 50, 40));

        hideNew.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        hideNew.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/blind-gray.png"))); // NOI18N
        hideNew.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                hideNewMouseClicked(evt);
            }
        });
        jPanel2.add(hideNew, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 250, 50, 40));

        showConfirm.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        showConfirm.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye-gray.png"))); // NOI18N
        showConfirm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                showConfirmMouseClicked(evt);
            }
        });
        jPanel2.add(showConfirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 330, 50, 40));

        hideConfirm.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        hideConfirm.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/blind-gray.png"))); // NOI18N
        hideConfirm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                hideConfirmMouseClicked(evt);
            }
        });
        jPanel2.add(hideConfirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 330, 50, 40));
        jPanel2.add(confirmPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 330, 430, 40));
        jPanel2.add(oldPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 140, 430, 40));
        jPanel2.add(newPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 250, 430, 40));

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jButton1.setText("Submit");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 430, -1, -1));

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/close.png"))); // NOI18N
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 0, 100, 70));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 640, 510));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 660, 530));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void showConfirmMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_showConfirmMouseClicked
        confirmPassword.setEchoChar((char)0);
        showConfirm.setVisible(false); 
        hideConfirm.setVisible(true);  
    }//GEN-LAST:event_showConfirmMouseClicked

    private void hideNewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hideNewMouseClicked
        newPassword.setEchoChar('*');
        showNew.setVisible(true);
        hideNew.setVisible(false);
    }//GEN-LAST:event_hideNewMouseClicked

    private void hideOldMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hideOldMouseClicked
        oldPassword.setEchoChar('*');
        showOld.setVisible(true);
        hideOld.setVisible(false);
    }//GEN-LAST:event_hideOldMouseClicked

    private void hideConfirmMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hideConfirmMouseClicked
        confirmPassword.setEchoChar('*');
        showConfirm.setVisible(true);  
        hideConfirm.setVisible(false); 
    }//GEN-LAST:event_hideConfirmMouseClicked

    private void showNewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_showNewMouseClicked
        newPassword.setEchoChar((char)0);
        showNew.setVisible(false);
        hideNew.setVisible(true);
    }//GEN-LAST:event_showNewMouseClicked

    private void showOldMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_showOldMouseClicked
        oldPassword.setEchoChar((char)0);
        showOld.setVisible(false);
        hideOld.setVisible(true);
    }//GEN-LAST:event_showOldMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        
        // 1. Get text from the password fields
    String oldP = new String(oldPassword.getPassword());
    String newP = new String(newPassword.getPassword());
    String confP = new String(confirmPassword.getPassword());

    // 2. Basic Validations
    if (oldP.isEmpty() || newP.isEmpty() || confP.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "All fields are required!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        return;
    }

    if (!newP.equals(confP)) {
        javax.swing.JOptionPane.showMessageDialog(this, "New password and confirmation do not match!", "Validation Error", javax.swing.JOptionPane.WARNING_MESSAGE);
        return;
    }

    if (newP.length() < 6) {
        javax.swing.JOptionPane.showMessageDialog(this, "New password must be at least 6 characters long.", "Weak Password", javax.swing.JOptionPane.WARNING_MESSAGE);
        return;
    }

    // 3. Call the Database Method
    config.config conf = new config.config();
    
    // Using the ID stored in your config's static variable
    int currentUserId = config.config.loggedInUserId; 

    if (conf.updatePassword(oldP, newP, currentUserId)) {
        javax.swing.JOptionPane.showMessageDialog(this, "Password updated successfully!");
        this.dispose(); // Close the change password window
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Incorrect old password. Please try again.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
    }
    
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked

        this.dispose();
    }//GEN-LAST:event_jLabel5MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(profileChangePass.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(profileChangePass.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(profileChangePass.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(profileChangePass.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new profileChangePass().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPasswordField confirmPassword;
    private javax.swing.JLabel hideConfirm;
    private javax.swing.JLabel hideNew;
    private javax.swing.JLabel hideOld;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPasswordField newPassword;
    private javax.swing.JPasswordField oldPassword;
    private javax.swing.JLabel showConfirm;
    private javax.swing.JLabel showNew;
    private javax.swing.JLabel showOld;
    // End of variables declaration//GEN-END:variables
}
