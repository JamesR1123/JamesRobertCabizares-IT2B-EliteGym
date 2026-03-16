package elitegym;


import config.config;
import static java.awt.SystemColor.text;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;



public class register extends javax.swing.JFrame {
    
    private javax.swing.ButtonGroup genderGroup;
    
    public register() {
        initComponents();
        
       
        pass1.setEchoChar('*');
        cpass.setEchoChar('*');

        // Show eye visible first
        showPass.setVisible(true);
        hidePass.setVisible(false);

        cshowPass.setVisible(true);
        chidePass.setVisible(false);
        genderGroup = new ButtonGroup();
        genderGroup.add(jRadioButton1);
        genderGroup.add(jRadioButton2);

        // Set default selection
        jRadioButton1.setSelected(true);
    }
    
    
private void formatBirthdate() {

        String text = birthdate.getText().replaceAll("[^0-9]", "");

        if (text.length() > 8) {
            text = text.substring(0, 8);
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            sb.append(text.charAt(i));

            if (i == 3 || i == 5) {
                sb.append("/");
            }
        }

        // Prevent infinite resetting
        if (!birthdate.getText().equals(sb.toString())) {
            birthdate.setText(sb.toString());
        }
}
    
private boolean isValidDate(String dateStr) {

        if (dateStr == null) return false;

        dateStr = dateStr.trim();

        if (!dateStr.matches("\\d{4}/\\d{2}/\\d{2}")) {
            return false;
        }

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
            LocalDate birthDate = LocalDate.parse(dateStr, formatter);

            LocalDate today = LocalDate.now();

            // ❌ Future date not allowed
            if (birthDate.isAfter(today)) {
                return false;
            }

            // ❌ Too old (older than 100 years)
            if (birthDate.isBefore(today.minusYears(100))) {
                return false;
            }

            // ❌ Too young (less than 10 years old)
            if (birthDate.isAfter(today.minusYears(10))) {
                return false;
            }

            return true;

        } catch (DateTimeParseException e) {
            return false;
        }
}



    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        fname = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        chidePass = new javax.swing.JLabel();
        hidePass = new javax.swing.JLabel();
        showPass = new javax.swing.JLabel();
        cshowPass = new javax.swing.JLabel();
        cpass = new javax.swing.JPasswordField();
        phone = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        birthdate = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        lname = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        pass1 = new javax.swing.JPasswordField();
        jLabel9 = new javax.swing.JLabel();
        login = new javax.swing.JLabel();
        email2 = new javax.swing.JTextField();
        type = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        securityQuestion = new javax.swing.JComboBox<>();
        securityAnswer = new javax.swing.JTextField();
        errorlabelCPass = new javax.swing.JLabel();
        errorlabelFname = new javax.swing.JLabel();
        errorlabelLname = new javax.swing.JLabel();
        errorlabelPnum = new javax.swing.JLabel();
        errorlabelEmail = new javax.swing.JLabel();
        errorlabelBirth = new javax.swing.JLabel();
        errorlabelSex = new javax.swing.JLabel();
        errorlabelAcctype = new javax.swing.JLabel();
        errorlabelSquestion = new javax.swing.JLabel();
        errorlabelPass = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 235, 150));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 26)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Sign Up");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, -1, -1));

        fname.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        fname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fnameActionPerformed(evt);
            }
        });
        jPanel2.add(fname, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 140, 200, 40));

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Last Name");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 120, -1, -1));

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jButton2.setText("Sign up");
        jButton2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton2MouseClicked(evt);
            }
        });
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 740, 410, 50));

        jSeparator1.setForeground(new java.awt.Color(31, 63, 195));
        jSeparator1.setAutoscrolls(true);
        jSeparator1.setPreferredSize(new java.awt.Dimension(50, 50));
        jPanel2.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 70, 90, 10));

        chidePass.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        chidePass.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/blind-gray.png"))); // NOI18N
        chidePass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                chidePassMouseClicked(evt);
            }
        });
        jPanel2.add(chidePass, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 650, 50, 50));

        hidePass.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        hidePass.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/blind-gray.png"))); // NOI18N
        hidePass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                hidePassMouseClicked(evt);
            }
        });
        jPanel2.add(hidePass, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 560, 50, 50));

        showPass.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        showPass.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye-gray.png"))); // NOI18N
        showPass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                showPassMouseClicked(evt);
            }
        });
        jPanel2.add(showPass, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 560, 50, 50));

        cshowPass.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        cshowPass.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye-gray.png"))); // NOI18N
        cshowPass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cshowPassMouseClicked(evt);
            }
        });
        jPanel2.add(cshowPass, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 650, 50, 50));

        cpass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cpassActionPerformed(evt);
            }
        });
        jPanel2.add(cpass, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 650, 410, 50));

        phone.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        phone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                phoneActionPerformed(evt);
            }
        });
        jPanel2.add(phone, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 230, 200, 40));

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Sex");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 330, 50, -1));

        birthdate.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        birthdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                birthdateActionPerformed(evt);
            }
        });
        birthdate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                birthdateKeyReleased(evt);
            }
        });
        jPanel2.add(birthdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 350, 200, 40));

        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("First Name");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 120, -1, -1));

        lname.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lnameActionPerformed(evt);
            }
        });
        jPanel2.add(lname, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, 200, 40));

        jLabel6.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Birthdate (YYYY/MM/DD)");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 330, -1, -1));

        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Confirm Password");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 630, -1, -1));

        jRadioButton1.setBackground(new java.awt.Color(0, 0, 0));
        jRadioButton1.setForeground(new java.awt.Color(255, 255, 255));
        jRadioButton1.setText("Male");
        jRadioButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jRadioButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 360, -1, -1));

        jRadioButton2.setBackground(new java.awt.Color(0, 0, 0));
        jRadioButton2.setForeground(new java.awt.Color(255, 255, 255));
        jRadioButton2.setText("Female");
        jRadioButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton2ActionPerformed(evt);
            }
        });
        jPanel2.add(jRadioButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 360, -1, -1));

        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Type");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 430, -1, -1));

        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Phone Number");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 210, -1, -1));

        pass1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pass1ActionPerformed(evt);
            }
        });
        jPanel2.add(pass1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 560, 410, 50));

        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Password");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 540, -1, -1));

        login.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        login.setForeground(new java.awt.Color(255, 255, 255));
        login.setText("Already have an Account? Log In Here");
        login.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                loginMouseClicked(evt);
            }
        });
        jPanel2.add(login, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 800, -1, -1));

        email2.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        email2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                email2ActionPerformed(evt);
            }
        });
        jPanel2.add(email2, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 230, 200, 40));

        type.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "(Choose Account Type)", "Member", "Trainer" }));
        jPanel2.add(type, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 450, 200, 40));

        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Email Address");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 210, -1, -1));

        securityQuestion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "(Security Question)", "What is your pet’s name?", "What is your favorite color?", "What city were you born in?" }));
        jPanel2.add(securityQuestion, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 420, 200, 40));

        securityAnswer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                securityAnswerActionPerformed(evt);
            }
        });
        jPanel2.add(securityAnswer, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 470, 200, 40));
        jPanel2.add(errorlabelCPass, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 700, 190, 20));
        jPanel2.add(errorlabelFname, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 180, 190, 20));
        jPanel2.add(errorlabelLname, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 180, 190, 20));
        jPanel2.add(errorlabelPnum, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 270, 190, 20));
        jPanel2.add(errorlabelEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 270, 190, 20));
        jPanel2.add(errorlabelBirth, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 390, 190, 20));
        jPanel2.add(errorlabelSex, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 390, 190, 20));
        jPanel2.add(errorlabelAcctype, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 490, 190, 20));
        jPanel2.add(errorlabelSquestion, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 510, 190, 20));
        jPanel2.add(errorlabelPass, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 610, 190, 20));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 630, 830));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 650, 850));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
String firstName = fname.getText().trim();
    String lastName = lname.getText().trim();
    String phoneNumber = phone.getText().trim();
    String birth = birthdate.getText().trim();
    String emailAddress = email2.getText().trim();
    String password = new String(pass1.getPassword());
    String confirmPassword = new String(cpass.getPassword());
    String question = securityQuestion.getSelectedItem().toString().trim();
    String answer = securityAnswer.getText().trim();

    // =========================
    // BASIC EMPTY FIELD CHECK
    // =========================
    if (firstName.isEmpty() || lastName.isEmpty() || phoneNumber.isEmpty()
            || birth.isEmpty() || emailAddress.isEmpty()
            || password.isEmpty() || confirmPassword.isEmpty()
            || answer.isEmpty()) {

        JOptionPane.showMessageDialog(this, "All fields are required!");
        return;
    }

    // =========================
    // BIRTHDATE FORMAT CHECK
    // =========================
  if (birth.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Birthdate is required!");
    return;
}

if (!isValidDate(birth)) {
    JOptionPane.showMessageDialog(this, "Invalid birthdate! Format must be YYYY/MM/DD");
    return;
}

    // =========================
    // PASSWORD MATCH CHECK
    // =========================
    if (!password.equals(confirmPassword)) {
        JOptionPane.showMessageDialog(this, "Passwords do not match!");
        return;
    }

    // =========================
    // SECURITY QUESTION CHECK
    // =========================
    if (question.equals("(Security Question)")) {
        JOptionPane.showMessageDialog(this, "Please select a security question!");
        return;
    }

    // =========================
    // ACCOUNT TYPE CHECK
    // =========================
    String accountType = type.getSelectedItem().toString();
    if (accountType.equals("(Choose Account Type)")) {
        JOptionPane.showMessageDialog(this, "Please select an account type!");
        return;
    }

    // =========================
    // GET GENDER
    // =========================
    String gender = jRadioButton1.isSelected() ? "Male" : "Female";

    // =========================
    // CALL DATABASE VALIDATION
    // =========================
    config con = new config();

    if (con.validateRegister(firstName, lastName, emailAddress, phoneNumber, birth,
            password, confirmPassword, gender, accountType, question, answer)) {

        JOptionPane.showMessageDialog(this, "Registration successful!");
        new login().setVisible(true);
        this.dispose();

    } else {
        JOptionPane.showMessageDialog(this, "Registration failed! Check your inputs.");
    }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton2MouseClicked

    }//GEN-LAST:event_jButton2MouseClicked

    private void fnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fnameActionPerformed

    private void cpassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cpassActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cpassActionPerformed

    private void phoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_phoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_phoneActionPerformed

    private void birthdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_birthdateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_birthdateActionPerformed

    private void lnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lnameActionPerformed

    private void jRadioButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButton1ActionPerformed

    private void jRadioButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButton2ActionPerformed

    private void pass1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pass1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pass1ActionPerformed

    private void loginMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_loginMouseClicked
       config con = new config();
       login log = new login();
       log.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_loginMouseClicked

    private void email2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_email2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_email2ActionPerformed

    private void showPassMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_showPassMouseClicked
        pass1.setEchoChar((char) 0);   // show password
        showPass.setVisible(false);
        hidePass.setVisible(true);
    }//GEN-LAST:event_showPassMouseClicked

    private void hidePassMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hidePassMouseClicked
        pass1.setEchoChar('*');        // hide password
        showPass.setVisible(true);
        hidePass.setVisible(false);
    }//GEN-LAST:event_hidePassMouseClicked

    private void cshowPassMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cshowPassMouseClicked
        cpass.setEchoChar((char) 0);   // show confirm password
        cshowPass.setVisible(false);
        chidePass.setVisible(true);
    }//GEN-LAST:event_cshowPassMouseClicked

    private void chidePassMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_chidePassMouseClicked
        cpass.setEchoChar('*');        // hide confirm password
        cshowPass.setVisible(true);
        chidePass.setVisible(false);
    }//GEN-LAST:event_chidePassMouseClicked

    private void securityAnswerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_securityAnswerActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_securityAnswerActionPerformed

    private void birthdateKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_birthdateKeyReleased
        formatBirthdate();
    }//GEN-LAST:event_birthdateKeyReleased

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stpassfault look and feel.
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
            java.util.logging.Logger.getLogger(register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new register().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField birthdate;
    private javax.swing.JLabel chidePass;
    private javax.swing.JPasswordField cpass;
    private javax.swing.JLabel cshowPass;
    private javax.swing.JTextField email2;
    private javax.swing.JLabel errorlabelAcctype;
    private javax.swing.JLabel errorlabelBirth;
    private javax.swing.JLabel errorlabelCPass;
    private javax.swing.JLabel errorlabelEmail;
    private javax.swing.JLabel errorlabelFname;
    private javax.swing.JLabel errorlabelLname;
    private javax.swing.JLabel errorlabelPass;
    private javax.swing.JLabel errorlabelPnum;
    private javax.swing.JLabel errorlabelSex;
    private javax.swing.JLabel errorlabelSquestion;
    private javax.swing.JTextField fname;
    private javax.swing.JLabel hidePass;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextField lname;
    private javax.swing.JLabel login;
    private javax.swing.JPasswordField pass1;
    private javax.swing.JTextField phone;
    private javax.swing.JTextField securityAnswer;
    private javax.swing.JComboBox<String> securityQuestion;
    private javax.swing.JLabel showPass;
    private javax.swing.JComboBox<String> type;
    // End of variables declaration//GEN-END:variables
}
