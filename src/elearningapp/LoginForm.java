package elearningapp;

import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import database.koneksi;

public class LoginForm extends javax.swing.JFrame {

    // ============================
    // DATA SEMENTARA SAAT LOGIN
    // ============================
    private String selectedAvatar = null;

    // ============================
    // CONSTRUCTOR
    // ============================
    public LoginForm() {
        initComponents();
        loadUserList();   // tampilkan daftar user lama
    }

    // ============================================================
    // SIMPAN USER BARU ATAU UPDATE USER YANG SUDAH ADA
    // ============================================================
    private void saveUser() {
        try {
            Connection conn = koneksi.getConnection();
            String nama = txtNama.getText().trim();

            // cek apakah nama sudah ada
            String cek = "SELECT id FROM users WHERE name=?";
            PreparedStatement psCheck = conn.prepareStatement(cek);
            psCheck.setString(1, nama);
            ResultSet rs = psCheck.executeQuery();

            int userId;

            if (rs.next()) {
                // user lama
                userId = rs.getInt("id");

                // update avatar jika berubah
                String update = "UPDATE users SET avatar=? WHERE id=?";
                PreparedStatement psUpdate = conn.prepareStatement(update);
                psUpdate.setString(1, selectedAvatar);
                psUpdate.setInt(2, userId);
                psUpdate.executeUpdate();
                psUpdate.close();

            } else {
                // user baru → INSERT
                String insert = "INSERT INTO users (name, avatar) VALUES (?, ?)";
                PreparedStatement psInsert =
                    conn.prepareStatement(insert, PreparedStatement.RETURN_GENERATED_KEYS);

                psInsert.setString(1, nama);
                psInsert.setString(2, selectedAvatar);
                psInsert.executeUpdate();

                ResultSet rs2 = psInsert.getGeneratedKeys();
                rs2.next();
                userId = rs2.getInt(1);

                psInsert.close();
            }

            psCheck.close();

            JOptionPane.showMessageDialog(this,
                "Selamat datang, " + nama + "!");

            // arahkan ke menu utama
            MainMenu menu = new MainMenu(userId, nama);
            menu.setVisible(true);
            this.dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Gagal menyimpan data: " + e.getMessage());
        }
    }
    
    

    // ============================================================
    // LOAD DAFTAR USER YANG SUDAH PERNAH LOGIN
    // ============================================================
    private void loadUserList() {
        try {
            Connection conn = koneksi.getConnection();

            String sql =
                "SELECT u.id, u.name, u.avatar, " +
                "   (SELECT COALESCE(SUM(score), 0) FROM game_results WHERE user_id = u.id) AS skor " +
                "FROM users u";


            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            pnlDaftarUser.removeAll();

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String avatar = rs.getString("avatar");
                int skor = rs.getInt("skor");

                // panel item user
                javax.swing.JPanel item = new javax.swing.JPanel();
                item.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

                // label info user
                javax.swing.JLabel lbl = new javax.swing.JLabel(
                    avatar + " - " + name + " : " + skor
                );

                item.add(lbl);

                // klik user untuk login cepat
                item.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
                item.addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseClicked(java.awt.event.MouseEvent e) {

                        JOptionPane.showMessageDialog(null,
                            "Masuk sebagai " + name);

                        MainMenu menu = new MainMenu(id, name);
                        menu.setVisible(true);
                        dispose();
                    }
                });

                pnlDaftarUser.add(item);
            }

            pnlDaftarUser.revalidate();
            pnlDaftarUser.repaint();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Gagal load user: " + e.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnAvatar1 = new javax.swing.JButton();
        btnAvatar2 = new javax.swing.JButton();
        btnAvatar3 = new javax.swing.JButton();
        txtNama = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        btnMulai = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlDaftarUser = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Pilih Avatar");

        btnAvatar1.setText("Avatar 1");
        btnAvatar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAvatar1ActionPerformed(evt);
            }
        });

        btnAvatar2.setText("Avatar 2");
        btnAvatar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAvatar2ActionPerformed(evt);
            }
        });

        btnAvatar3.setText("Avatar 3");
        btnAvatar3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAvatar3ActionPerformed(evt);
            }
        });

        txtNama.setText("Siapa Nama Kamu ?");

        jLabel2.setText("Nama :");

        btnMulai.setText("Mulai Belajar");
        btnMulai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMulaiActionPerformed(evt);
            }
        });

        pnlDaftarUser.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlDaftarUser.setLayout(new javax.swing.BoxLayout(pnlDaftarUser, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane1.setViewportView(pnlDaftarUser);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(106, 106, 106)
                        .addComponent(btnMulai))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addComponent(jLabel2)
                        .addGap(28, 28, 28)
                        .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(99, 99, 99)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(128, 128, 128)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(btnAvatar1)
                        .addGap(18, 18, 18)
                        .addComponent(btnAvatar2)
                        .addGap(33, 33, 33)
                        .addComponent(btnAvatar3)))
                .addContainerGap(130, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(156, 156, 156)
                                .addComponent(btnMulai))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(55, 55, 55)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAvatar1)
                            .addComponent(btnAvatar2)
                            .addComponent(btnAvatar3))
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAvatar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAvatar1ActionPerformed
        selectedAvatar = "avatar1.png";
    }//GEN-LAST:event_btnAvatar1ActionPerformed

    private void btnAvatar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAvatar2ActionPerformed
        selectedAvatar = "avatar2.png";
    }//GEN-LAST:event_btnAvatar2ActionPerformed

    private void btnAvatar3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAvatar3ActionPerformed
        selectedAvatar = "avatar3.png";
    }//GEN-LAST:event_btnAvatar3ActionPerformed

    private void btnMulaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMulaiActionPerformed
        if (selectedAvatar == null) {
            JOptionPane.showMessageDialog(this, "Pilih avatar terlebih dahulu!");
            return;
        }

        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan nama!");
            return;
        }

        saveUser();
    }//GEN-LAST:event_btnMulaiActionPerformed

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
            java.util.logging.Logger.getLogger(LoginForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LoginForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LoginForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LoginForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAvatar1;
    private javax.swing.JButton btnAvatar2;
    private javax.swing.JButton btnAvatar3;
    private javax.swing.JButton btnMulai;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlDaftarUser;
    private javax.swing.JTextField txtNama;
    // End of variables declaration//GEN-END:variables
}
