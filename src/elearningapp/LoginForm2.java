package elearningapp;

import database.koneksi;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.sound.sampled.*;
import java.net.URL;

public class LoginForm2 extends JFrame {

    private String selectedAvatar = null;
    private Font mainFont;
    private Clip bgmClip;

    JTextField txtNama;
    private java.util.List<CircleAvatar> avatarList = new java.util.ArrayList<>();

    public LoginForm2() {
        setTitle("Login | E-Learning Anak");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setContentPane(new BackgroundPanel());
        setLayout(null);

        loadCustomFont();
        initUI();
        playBGM();
    }

    class BackgroundPanel extends JPanel {
        private Image bg;

        public BackgroundPanel() {
            bg = new ImageIcon(getClass().getResource("/elearningapp/assets/bg_login.png")).getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
        }
    }

    class PulseLabel extends JLabel {

        private float anim = 0f;
        private boolean growing = true;

        public PulseLabel(String text) {
            super(text, SwingConstants.CENTER);

            Timer t = new Timer(10, e -> {
                if (growing) {
                    anim += 0.015f;
                    if (anim >= 2f) growing = false;
                } else {
                    anim -= 0.015f;
                    if (anim <= 0f) growing = true;
                }
                repaint();
            });
            t.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            float baseSize = 48f;
            float pulse = 1f + anim * 0.08f;
            g2.setFont(getFont().deriveFont(baseSize * pulse));

            FontMetrics fm = g2.getFontMetrics();
            int textW = fm.stringWidth(getText());
            int textH = fm.getAscent();

            int x = (getWidth() - textW) / 2;
            int y = (getHeight() + textH) / 2;

            g2.setColor(getForeground());
            g2.drawString(getText(), x, y);

            g2.dispose();
        }
    }

    class CircleAvatar extends JPanel {

        private Image img;
        private boolean isSelected = false;
        private boolean isHovered = false;
        private float scale = 1.0f;
        private Timer hoverTimer;
        private String file;

        public CircleAvatar(String file) {
            this.file = file;

            setPreferredSize(new Dimension(220, 220));
            setOpaque(false);

            img = new ImageIcon(getClass().getResource("/elearningapp/assets/" + file))
                    .getImage()
                    .getScaledInstance(120, 120, Image.SCALE_SMOOTH);

            setCursor(new Cursor(Cursor.HAND_CURSOR));

            hoverTimer = new Timer(15, e -> {
                float target = isHovered ? 1.12f : 1.0f;
                scale += (target - scale) * 0.18f;
                repaint();
            });
            hoverTimer.start();

            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { isHovered = true; }
                @Override public void mouseExited(MouseEvent e) { isHovered = false; }
                @Override public void mouseClicked(MouseEvent e) {
                    selectedAvatar = file;
                    setSelectedAvatar(CircleAvatar.this);
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int base = 170;
            int size = (int) (base * scale);
            int offset = (getWidth() - size) / 2;

            Color borderColor = (isSelected || isHovered)
                    ? new Color(255, 227, 90)
                    : new Color(93, 151, 245);

            g2.setColor(borderColor);
            g2.fillOval(offset, offset, size, size);

            g2.setColor(Color.WHITE);
            g2.fillOval(offset + 10, offset + 10, size - 20, size - 20);

            int imgSize = (int) (120 * scale);
            g2.drawImage(img,
                    offset + (size - imgSize) / 2,
                    offset + (size - imgSize) / 2,
                    imgSize, imgSize, this);

            g2.dispose();
        }

        public void setSelected(boolean value) {
            this.isSelected = value;
            repaint();
        }
    }

    private void setSelectedAvatar(CircleAvatar selected) {
        for (CircleAvatar av : avatarList) av.setSelected(false);
        selected.setSelected(true);
    }

    private void loadCustomFont() {
        try {
            mainFont = Font.createFont(
                    Font.TRUETYPE_FONT,
                    getClass().getResourceAsStream("/elearningapp/assets/Vaseline Extra.ttf")
            );
        } catch (Exception e) {
            mainFont = new Font("Arial", Font.BOLD, 26);
        }
    }

    private void initUI() {

        PulseLabel lblTitle = new PulseLabel("PILIH AVATAR KAMU");
        lblTitle.setForeground(new Color(42, 57, 90));
        lblTitle.setFont(mainFont);
        lblTitle.setBounds(200, 20, 500, 80);
        add(lblTitle);

        CircleAvatar avatar1 = new CircleAvatar("avatar1.png");
        avatar1.setBounds(100, 140, 220, 220);
        avatarList.add(avatar1);
        add(avatar1);

        CircleAvatar avatar2 = new CircleAvatar("avatar2.png");
        avatar2.setBounds(340, 140, 220, 220);
        avatarList.add(avatar2);
        add(avatar2);

        CircleAvatar avatar3 = new CircleAvatar("avatar3.png");
        avatar3.setBounds(580, 140, 220, 220);
        avatarList.add(avatar3);
        add(avatar3);

        JLabel lblNama = new JLabel("Nama:");
        lblNama.setFont(mainFont.deriveFont(30f));
        lblNama.setForeground(new Color(42, 57, 90));
        lblNama.setBounds(250, 360, 120, 40);
        add(lblNama);

        txtNama = new JTextField();
        txtNama.setFont(mainFont.deriveFont(26f));
        txtNama.setHorizontalAlignment(JTextField.CENTER);
        txtNama.setBounds(360, 360, 260, 45);
        add(txtNama);

        JButton btnMulai = new CleanAnimatedButton("MULAI BELAJAR");
        btnMulai.setFont(mainFont.deriveFont(34f));
        btnMulai.setBounds(240, 420, 420, 110);
        btnMulai.setForeground(new Color(42, 57, 90));
        btnMulai.addActionListener(e -> handleLogin());
        add(btnMulai);
    }

    class CleanAnimatedButton extends JButton {

        private float anim = 0f;
        private Timer t;

        private final Color base = new Color(255, 217, 102);
        private final Color hoverCol = new Color(255, 230, 140);
        private final Color border = new Color(215, 170, 60);

        public CleanAnimatedButton(String text) {
            super(text);

            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            t = new Timer(16, e -> {
                float target = getModel().isRollover() ? 1f : 0f;
                anim += (target - anim) * 0.15f;
                repaint();
            });
            t.start();
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int arc = h / 2;

            Color blend = new Color(
                (int)(base.getRed() + (hoverCol.getRed() - base.getRed()) * anim),
                (int)(base.getGreen() + (hoverCol.getGreen() - base.getGreen()) * anim),
                (int)(base.getBlue() + (hoverCol.getBlue() - base.getBlue()) * anim)
            );

            g2.setColor(blend);
            g2.fillRoundRect(0, 0, w, h, arc, arc);

            g2.setColor(border);
            g2.setStroke(new BasicStroke(4f));
            g2.drawRoundRect(2, 2, w - 4, h - 4, arc, arc);

            String text = getText();
            g2.setFont(getFont());

            g2.setColor(getForeground());
            FontMetrics fm = g2.getFontMetrics();
            int textW = fm.stringWidth(text);
            int textH = fm.getAscent();

            g2.drawString(text, (w - textW) / 2, (h + textH) / 2 - 4);

            g2.dispose();
        }
    }

    private void playBGM() {
        try {
            URL url = getClass().getResource("/elearningapp/assets/bgm.wav");

            if (url == null) return;

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(url);

            bgmClip = AudioSystem.getClip();
            bgmClip.open(audioStream);
            bgmClip.loop(Clip.LOOP_CONTINUOUSLY);
            bgmClip.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleLogin() {
        if (selectedAvatar == null) {
            JOptionPane.showMessageDialog(this, "Pilih avatar dulu!");
            return;
        }

        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan nama!");
            return;
        }

        if (bgmClip != null) bgmClip.stop();

        saveUser(nama, selectedAvatar);
    }

    private void saveUser(String nama, String avatar) {
        try {
            Connection conn = koneksi.getConnection();

            // 1. Cek apakah nama sudah ada
            String cek = "SELECT id FROM users WHERE name = ?";
            PreparedStatement psCheck = conn.prepareStatement(cek);
            psCheck.setString(1, nama);
            ResultSet rs = psCheck.executeQuery();

            int userId;

            if (rs.next()) {
                // USER LAMA
                userId = rs.getInt("id");

                String update = "UPDATE users SET avatar = ? WHERE id = ?";
                PreparedStatement psUpdate = conn.prepareStatement(update);
                psUpdate.setString(1, avatar);
                psUpdate.setInt(2, userId);
                psUpdate.executeUpdate();
                psUpdate.close();

            } else {
                // USER BARU
                String insert = "INSERT INTO users (name, avatar) VALUES (?, ?)";
                PreparedStatement psInsert = conn.prepareStatement(insert, Statement.RETURN_GENERATED_KEYS);

                psInsert.setString(1, nama);
                psInsert.setString(2, avatar);
                psInsert.executeUpdate();

                ResultSet rs2 = psInsert.getGeneratedKeys();
                rs2.next();
                userId = rs2.getInt(1);

                psInsert.close();
            }

            psCheck.close();

            JOptionPane.showMessageDialog(this, "Selamat datang " + nama + "!");

            new MainMenu(userId, nama).setVisible(true);
            dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan user: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginForm2().setVisible(true));
    }
}
