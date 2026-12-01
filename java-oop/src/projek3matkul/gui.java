package projek3matkul;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class gui extends JFrame {
    private JPanel currentPanel;
    private Connection dbConn;
    private DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private Color primaryColor = new Color(52, 152, 219);
    private Color successColor = new Color(39, 174, 96);
    private Color dangerColor = new Color(231, 76, 60);
    private Color bgColor = new Color(236, 240, 241);

    public gui() {
        setTitle("Aplikasi Absensi Karyawan");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        UIManager.put("Button.font", new Font("Segoe UI", Font.PLAIN, 12));
        UIManager.put("Label.font", new Font("Segoe UI", Font.PLAIN, 12));
        UIManager.put("TextField.font", new Font("Segoe UI", Font.PLAIN, 12));
        initDB();
        showLogin();
        setVisible(true);
    }

    void initDB() {
        try {
            Class.forName("org.postgresql.Driver");
            dbConn = DriverManager.getConnection("jdbc:postgresql://localhost:1123/tracking_olahraga", "postgres", "gunawanganteng");
            try (Statement st = dbConn.createStatement()) {
                st.executeUpdate("CREATE TABLE IF NOT EXISTS employees (id SERIAL PRIMARY KEY, name VARCHAR(200), nip VARCHAR(20) UNIQUE, phone VARCHAR(50), position VARCHAR(100))");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS attendance (id SERIAL PRIMARY KEY, nip VARCHAR(20), name VARCHAR(200), type VARCHAR(20), ts TIMESTAMP)");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    void showPanel(JPanel panel) {
        if (currentPanel != null) getContentPane().remove(currentPanel);
        currentPanel = panel;
        add(panel);
        revalidate();
        repaint();
    }

    // ============ Frame 1: Login ============
    void showLogin() {
        JPanel panel = createPanel();
        JLabel title = new JLabel("LOGIN ABSENSI");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setHorizontalAlignment(JLabel.CENTER);

        JTextField email = new JTextField(20);
        email.setBorder(createBorder());
        JPasswordField pass = new JPasswordField(20);
        pass.setBorder(createBorder());

        JButton login = createButton("Login", primaryColor);
        JLabel err = new JLabel();
        err.setForeground(dangerColor);

        login.addActionListener(e -> {
            if (verifyLogin(email.getText(), new String(pass.getPassword()))) {
                showDashboard();
            } else {
                err.setText("Login gagal!");
            }
        });

        JPanel form = new JPanel(new GridLayout(3, 1, 0, 10));
        form.setOpaque(false);
        form.add(email);
        form.add(pass);
        form.add(login);

        panel.add(Box.createVerticalStrut(80));
        panel.add(title);
        panel.add(Box.createVerticalStrut(30));
        panel.add(form);
        panel.add(Box.createVerticalStrut(20));
        panel.add(err);

        showPanel(panel);
    }

    boolean verifyLogin(String email, String password) {
        try (PreparedStatement ps = dbConn.prepareStatement("SELECT * FROM users WHERE email=?")) {
            ps.setString(1, email);
            return ps.executeQuery().next();
        } catch (Exception e) {
            return false;
        }
    }

    // ============ Frame 2: Dashboard ============
    void showDashboard() {
        JPanel panel = createPanel();
        JLabel title = new JLabel("DASHBOARD");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setHorizontalAlignment(JLabel.CENTER);

        JButton absenMasuk = createButton("Absen Masuk", primaryColor);
        JButton absenKeluar = createButton("Absen Keluar", primaryColor);
        JButton absenLembur = createButton("Absen Lembur", primaryColor);
        JButton laporan = createButton("Laporan", primaryColor);
        JButton dataKaryawan = createButton("Data Karyawan", primaryColor);
        JButton logout = createButton("Logout", dangerColor);

        absenMasuk.addActionListener(e -> showCheckIn());
        absenKeluar.addActionListener(e -> showCheckOut());
        absenLembur.addActionListener(e -> showLembur());
        laporan.addActionListener(e -> showReport());
        dataKaryawan.addActionListener(e -> showEmployeeList());
        logout.addActionListener(e -> showLogin());

        JPanel btnPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        btnPanel.setOpaque(false);
        btnPanel.add(absenMasuk); btnPanel.add(absenKeluar); btnPanel.add(absenLembur);
        btnPanel.add(laporan); btnPanel.add(dataKaryawan); btnPanel.add(logout);

        panel.add(Box.createVerticalStrut(40));
        panel.add(title);
        panel.add(Box.createVerticalStrut(30));
        panel.add(btnPanel);

        showPanel(panel);
    }

    // ============ Frame 3: Check-in ============
    void showCheckIn() {
        JPanel panel = createPanel();
        JLabel title = createTitle("ABSEN MASUK");
        JTextField nama = createTextField("Nama");
        JTextField nip = createTextField("NIP (11 digit)");
        nip.addKeyListener(new KeyAdapter() { public void keyTyped(KeyEvent e) { if (!Character.isDigit(e.getKeyChar())) e.consume(); } });

        JRadioButton checkin = new JRadioButton("Check-in");
        JRadioButton izin = new JRadioButton("Izin");
        ButtonGroup bg = new ButtonGroup();
        bg.add(checkin); bg.add(izin);
        JPanel togglePanel = new JPanel(); togglePanel.setOpaque(false);
        togglePanel.add(checkin); togglePanel.add(izin);

        JLabel output = new JLabel();
        JButton submit = createButton("Kirim", successColor);

        submit.addActionListener(e -> {
            if (nama.getText().isEmpty() || nip.getText().isEmpty() || bg.getSelection() == null) {
                output.setText("Lengkapi semua field!"); output.setForeground(dangerColor); return;
            }
            if (nip.getText().length() != 11) {
                output.setText("NIP harus 11 digit!"); output.setForeground(dangerColor); return;
            }
            String type = checkin.isSelected() ? "CHECKIN" : "IZIN";
            String ts = LocalDateTime.now().format(fmt);
            try (PreparedStatement ps = dbConn.prepareStatement("INSERT INTO attendance(nip,name,type,ts) VALUES(?,?,?,?)")) {
                ps.setString(1, nip.getText()); ps.setString(2, nama.getText()); ps.setString(3, type); ps.setObject(4, LocalDateTime.now());
                ps.executeUpdate();
                checkin.setSelected(false); izin.setSelected(false);
                output.setText("✓ Tercatat: " + nama.getText() + " | " + nip.getText() + " @ " + ts);
                output.setForeground(successColor);
            } catch (Exception ex) { output.setText("Gagal: " + ex.getMessage()); output.setForeground(dangerColor); }
        });

        JButton back = createButton("⟵ Kembali", new Color(149, 165, 166));
        back.addActionListener(e -> showDashboard());

        panel.add(Box.createVerticalStrut(30));
        panel.add(title);
        panel.add(Box.createVerticalStrut(20));
        panel.add(nama);
        panel.add(nip);
        panel.add(togglePanel);
        panel.add(submit);
        panel.add(output);
        panel.add(Box.createVerticalStrut(10));
        panel.add(back);

        showPanel(panel);
    }

    // ============ Frame 4: Check-out ============
    void showCheckOut() {
        JPanel panel = createPanel();
        JLabel title = createTitle("ABSEN KELUAR");
        JTextField nama = createTextField("Nama");
        JTextField nip = createTextField("NIP (11 digit)");
        nip.addKeyListener(new KeyAdapter() { public void keyTyped(KeyEvent e) { if (!Character.isDigit(e.getKeyChar())) e.consume(); } });

        JRadioButton checkout = new JRadioButton("Check-out");
        JRadioButton izin = new JRadioButton("Izin");
        ButtonGroup bg = new ButtonGroup();
        bg.add(checkout); bg.add(izin);
        JPanel togglePanel = new JPanel(); togglePanel.setOpaque(false);
        togglePanel.add(checkout); togglePanel.add(izin);

        JLabel output = new JLabel();
        JButton submit = createButton("Kirim", successColor);

        submit.addActionListener(e -> {
            if (nama.getText().isEmpty() || nip.getText().isEmpty() || bg.getSelection() == null) {
                output.setText("Lengkapi semua field!"); output.setForeground(dangerColor); return;
            }
            if (nip.getText().length() != 11) {
                output.setText("NIP harus 11 digit!"); output.setForeground(dangerColor); return;
            }
            String type = checkout.isSelected() ? "CHECKOUT" : "IZIN";
            String ts = LocalDateTime.now().format(fmt);
            try (PreparedStatement ps = dbConn.prepareStatement("INSERT INTO attendance(nip,name,type,ts) VALUES(?,?,?,?)")) {
                ps.setString(1, nip.getText()); ps.setString(2, nama.getText()); ps.setString(3, type); ps.setObject(4, LocalDateTime.now());
                ps.executeUpdate();
                checkout.setSelected(false); izin.setSelected(false);
                output.setText("✓ Tercatat: " + nama.getText() + " | " + nip.getText() + " @ " + ts);
                output.setForeground(successColor);
            } catch (Exception ex) { output.setText("Gagal: " + ex.getMessage()); output.setForeground(dangerColor); }
        });

        JButton back = createButton("⟵ Kembali", new Color(149, 165, 166));
        back.addActionListener(e -> showDashboard());

        panel.add(Box.createVerticalStrut(30));
        panel.add(title);
        panel.add(Box.createVerticalStrut(20));
        panel.add(nama);
        panel.add(nip);
        panel.add(togglePanel);
        panel.add(submit);
        panel.add(output);
        panel.add(Box.createVerticalStrut(10));
        panel.add(back);

        showPanel(panel);
    }

    // ============ Frame 5: Lembur ============
    void showLembur() {
        JPanel panel = createPanel();
        JLabel title = createTitle("ABSEN LEMBUR");
        JTextField nama = createTextField("Nama");
        JTextField nip = createTextField("NIP (11 digit)");
        nip.addKeyListener(new KeyAdapter() { public void keyTyped(KeyEvent e) { if (!Character.isDigit(e.getKeyChar())) e.consume(); } });

        JLabel output = new JLabel();
        JButton submit = createButton("Request Lembur", successColor);

        submit.addActionListener(e -> {
            if (nama.getText().isEmpty() || nip.getText().isEmpty()) {
                output.setText("Lengkapi nama & NIP!"); output.setForeground(dangerColor); return;
            }
            if (nip.getText().length() != 11) {
                output.setText("NIP harus 11 digit!"); output.setForeground(dangerColor); return;
            }
            String ts = LocalDateTime.now().format(fmt);
            try (PreparedStatement ps = dbConn.prepareStatement("INSERT INTO attendance(nip,name,type,ts) VALUES(?,?,?,?)")) {
                ps.setString(1, nip.getText()); ps.setString(2, nama.getText()); ps.setString(3, "LEMBUR"); ps.setObject(4, LocalDateTime.now());
                ps.executeUpdate();
                output.setText("✓ Lembur tercatat: " + nama.getText() + " | " + nip.getText() + " @ " + ts);
                output.setForeground(successColor);
            } catch (Exception ex) { output.setText("Gagal: " + ex.getMessage()); output.setForeground(dangerColor); }
        });

        JButton back = createButton("⟵ Kembali", new Color(149, 165, 166));
        back.addActionListener(e -> showDashboard());

        panel.add(Box.createVerticalStrut(30));
        panel.add(title);
        panel.add(Box.createVerticalStrut(20));
        panel.add(nama);
        panel.add(nip);
        panel.add(submit);
        panel.add(output);
        panel.add(Box.createVerticalStrut(10));
        panel.add(back);

        showPanel(panel);
    }

    // ============ Frame 6: Laporan ============
    void showReport() {
        JPanel panel = createPanel();
        JLabel title = createTitle("LAPORAN BULANAN");
        JTextField filterNip = createTextField("Filter NIP (opsional)");
        JButton load = createButton("Muat Laporan", primaryColor);
        JTextArea result = new JTextArea(15, 60); result.setEditable(false); result.setFont(new Font("Monospaced", Font.PLAIN, 11));

        load.addActionListener(e -> {
            String nipf = filterNip.getText().trim();
            StringBuilder sb = new StringBuilder();
            try (PreparedStatement ps = dbConn.prepareStatement("SELECT nip,name,type,count(*) as cnt FROM attendance WHERE ts >= date_trunc('month', current_date) " + (nipf.isEmpty() ? "" : "AND nip=? ") + "GROUP BY nip,name,type ORDER BY nip")) {
                if (!nipf.isEmpty()) ps.setString(1, nipf);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    sb.append(rs.getString("nip")).append(" | ").append(rs.getString("name")).append(" | ").append(rs.getString("type")).append(": ").append(rs.getInt("cnt")).append("\n");
                }
            } catch (Exception ex) { sb.append("Error: ").append(ex.getMessage()); }
            result.setText(sb.toString());
        });

        JButton back = createButton("⟵ Kembali", new Color(149, 165, 166));
        back.addActionListener(e -> showDashboard());

        panel.add(Box.createVerticalStrut(20));
        panel.add(title);
        panel.add(Box.createVerticalStrut(10));
        panel.add(filterNip);
        panel.add(load);
        panel.add(new JScrollPane(result));
        panel.add(back);

        showPanel(panel);
    }

    // ============ Frame Data Karyawan ============
    void showEmployeeList() {
        JPanel panel = createPanel();
        JLabel title = createTitle("DATA KARYAWAN");
        DefaultTableModel model = new DefaultTableModel(new String[]{"Nama", "NIP", "Telp", "Jabatan"}, 0);
        JTable table = new JTable(model);

        JButton add = createButton("Tambah Karyawan", successColor);
        JButton remove = createButton("Kurangi Karyawan", dangerColor);
        JButton back = createButton("⟵ Kembali", new Color(149, 165, 166));

        add.addActionListener(e -> showAddEmployee());
        remove.addActionListener(e -> showRemoveEmployee());
        back.addActionListener(e -> showDashboard());

        refreshEmployeeTable(model);

        JPanel btnPanel = new JPanel(); btnPanel.setOpaque(false);
        btnPanel.add(add); btnPanel.add(remove); btnPanel.add(back);

        panel.add(Box.createVerticalStrut(20));
        panel.add(title);
        panel.add(Box.createVerticalStrut(10));
        panel.add(new JScrollPane(table));
        panel.add(btnPanel);

        showPanel(panel);
    }

    void refreshEmployeeTable(DefaultTableModel model) {
        model.setRowCount(0);
        try (PreparedStatement ps = dbConn.prepareStatement("SELECT name,nip,phone,position FROM employees ORDER BY name")) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{rs.getString("name"), rs.getString("nip"), rs.getString("phone"), rs.getString("position")});
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    void showAddEmployee() {
        JPanel panel = createPanel();
        JLabel title = createTitle("TAMBAH KARYAWAN");
        JTextField nama = createTextField("Nama");
        JTextField nip = createTextField("NIP (11 digit)");
        JTextField phone = createTextField("No. Telepon");
        JTextField job = createTextField("Jabatan");
        nip.addKeyListener(new KeyAdapter() { public void keyTyped(KeyEvent e) { if (!Character.isDigit(e.getKeyChar())) e.consume(); } });

        JLabel output = new JLabel();
        JButton tambah = createButton("Tambah", successColor);
        JButton back = createButton("⟵ Kembali", new Color(149, 165, 166));

        tambah.addActionListener(e -> {
            if (nama.getText().isEmpty() || nip.getText().isEmpty()) {
                output.setText("Nama & NIP wajib!"); output.setForeground(dangerColor); return;
            }
            if (nip.getText().length() != 11) {
                output.setText("NIP harus 11 digit!"); output.setForeground(dangerColor); return;
            }
            try (PreparedStatement ps = dbConn.prepareStatement("INSERT INTO employees(name,nip,phone,position) VALUES(?,?,?,?)")) {
                ps.setString(1, nama.getText()); ps.setString(2, nip.getText()); ps.setString(3, phone.getText()); ps.setString(4, job.getText());
                ps.executeUpdate();
                output.setText("✓ Berhasil ditambah!"); output.setForeground(successColor);
            } catch (Exception ex) { output.setText("Gagal: " + ex.getMessage()); output.setForeground(dangerColor); }
        });

        back.addActionListener(e -> showEmployeeList());

        panel.add(Box.createVerticalStrut(20));
        panel.add(title);
        panel.add(Box.createVerticalStrut(15));
        panel.add(nama); panel.add(nip); panel.add(phone); panel.add(job);
        panel.add(tambah);
        panel.add(output);
        panel.add(back);

        showPanel(panel);
    }

    void showRemoveEmployee() {
        JPanel panel = createPanel();
        JLabel title = createTitle("KURANGI KARYAWAN");
        JTextField nip = createTextField("NIP (11 digit)");
        nip.addKeyListener(new KeyAdapter() { public void keyTyped(KeyEvent e) { if (!Character.isDigit(e.getKeyChar())) e.consume(); } });

        JLabel output = new JLabel();
        JButton hapus = createButton("Hapus", dangerColor);
        JButton back = createButton("⟵ Kembali", new Color(149, 165, 166));

        hapus.addActionListener(e -> {
            if (nip.getText().isEmpty()) {
                output.setText("NIP wajib!"); output.setForeground(dangerColor); return;
            }
            if (nip.getText().length() != 11) {
                output.setText("NIP harus 11 digit!"); output.setForeground(dangerColor); return;
            }
            try (PreparedStatement ps = dbConn.prepareStatement("DELETE FROM employees WHERE nip=?")) {
                ps.setString(1, nip.getText());
                int r = ps.executeUpdate();
                if (r > 0) { output.setText("✓ Berhasil dihapus!"); output.setForeground(successColor); }
                else { output.setText("Tidak ditemukan!"); output.setForeground(dangerColor); }
            } catch (Exception ex) { output.setText("Gagal: " + ex.getMessage()); output.setForeground(dangerColor); }
        });

        back.addActionListener(e -> showEmployeeList());

        panel.add(Box.createVerticalStrut(20));
        panel.add(title);
        panel.add(Box.createVerticalStrut(20));
        panel.add(nip);
        panel.add(hapus);
        panel.add(output);
        panel.add(Box.createVerticalStrut(20));
        panel.add(back);

        showPanel(panel);
    }

    // ============ Helper Methods ============
    JPanel createPanel() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(bgColor);
        p.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        return p;
    }

    JLabel createTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 22));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    JTextField createTextField(String hint) {
        JTextField tf = new JTextField(25);
        tf.setBorder(createBorder());
        tf.setMaximumSize(new Dimension(400, 40));
        tf.setAlignmentX(Component.CENTER_ALIGNMENT);
        return tf;
    }

    JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btn.setMaximumSize(new Dimension(250, 45));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    javax.swing.border.Border createBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 2),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new gui());
    }
}
