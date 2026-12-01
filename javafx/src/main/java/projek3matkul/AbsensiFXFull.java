package projek3matkul;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AbsensiFXFull extends Application {

    private Stage primaryStage;
    private Scene loginScene, dashboardScene;

    // Dashboard components
    private BorderPane dashboardRoot;
    private VBox sidebar;
    private StackPane contentArea;

    // Data Karyawan
    private TableView<Karyawan> tableKaryawan;
    private TextField tfNama, tfNip, tfJabatan, tfTelp;

    // Absensi components
    private TableView<Karyawan> tableAbsensi;
    private VBox statsPanel;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        showLogin();
    }

    // ================= LOGIN =================
    private void showLogin() {
        ImageView logo = new ImageView(new Image("file:logo.png", 150, 150, true, true));

        TextField tfEmail = new TextField();
        tfEmail.setPromptText("Email");

        PasswordField pf = new PasswordField();
        pf.setPromptText("Password");

        TextField tfShow = new TextField();
        tfShow.setManaged(false);
        tfShow.setVisible(false);

        CheckBox cb = new CheckBox("Show Password");
        cb.setOnAction(e -> {
            if (cb.isSelected()) {
                tfShow.setText(pf.getText());
                tfShow.setVisible(true);
                tfShow.setManaged(true);
                pf.setVisible(false);
                pf.setManaged(false);
            } else {
                pf.setText(tfShow.getText());
                pf.setVisible(true);
                pf.setManaged(true);
                tfShow.setVisible(false);
                tfShow.setManaged(false);
            }
        });

        Label info = new Label();

        Button login = new Button("LOGIN");
        login.setOnAction(e -> {
            String pwd = cb.isSelected() ? tfShow.getText() : pf.getText();
            if (Database.authenticateAdmin(tfEmail.getText(), CryptoUtil.encrypt(pwd))) {
                showDashboard();
            } else {
                info.setText("Login gagal");
            }
        });

        VBox root = new VBox(10, logo, tfEmail, pf, tfShow, cb, login, info);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.getStyleClass().add("login-container");

        logo.getStyleClass().add("logo");
        tfEmail.getStyleClass().add("text-field");
        pf.getStyleClass().add("password-field");
        tfShow.getStyleClass().add("text-field");
        cb.getStyleClass().add("check-box");
        login.getStyleClass().add("button");
        info.getStyleClass().add("info-label");

        loginScene = new Scene(root, 400, 520);
        loginScene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        primaryStage.setScene(loginScene);
        primaryStage.setTitle("Login Absensi");
        primaryStage.show();
    }

    // ================= DASHBOARD =================
    private void showDashboard() {
        dashboardRoot = new BorderPane();
        dashboardRoot.getStyleClass().add("dashboard-root");
        dashboardRoot.setPadding(new Insets(20));

        createSidebar();
        createContentArea();

        dashboardScene = new Scene(dashboardRoot, 1000, 600);
        dashboardScene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        primaryStage.setScene(dashboardScene);
        primaryStage.setTitle("Dashboard Absensi");

        // Default to Data Karyawan
        showDataKaryawan();
    }

    private void createSidebar() {
        sidebar = new VBox(10);
        sidebar.getStyleClass().add("sidebar");
        sidebar.setPrefWidth(200);

        Label title = new Label("☕ CAFE");
        title.getStyleClass().add("sidebar-title");

        Button[] buttons = {
            new Button("📥 Absen Masuk"),
            new Button("📤 Absen Keluar"),
            new Button("⏰ Absen Lembur"),
            new Button("📊 Laporan"),
            new Button("👥 Data Karyawan"),
            new Button("🚪 Logout")
        };

        for (Button btn : buttons) {
            btn.getStyleClass().add("sidebar-button");
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setOnAction(e -> handleSidebarAction(btn.getText()));
        }

        sidebar.getChildren().addAll(title);
        sidebar.getChildren().addAll(buttons);

        dashboardRoot.setLeft(sidebar);
    }

    private void createContentArea() {
        contentArea = new StackPane();
        contentArea.getStyleClass().add("content-area");
        dashboardRoot.setCenter(contentArea);
    }

    private void handleSidebarAction(String text) {
        switch (text) {
            case "📥 Absen Masuk" -> showAbsenMasuk();
            case "📤 Absen Keluar" -> showAbsenKeluar();
            case "⏰ Absen Lembur" -> showAbsenLembur();
            case "📊 Laporan" -> showLaporan();
            case "👥 Data Karyawan" -> showDataKaryawan();
            case "🚪 Logout" -> {
                int confirm = new Alert(Alert.AlertType.CONFIRMATION, "Apakah Anda yakin ingin logout?", ButtonType.YES, ButtonType.NO).showAndWait().orElse(ButtonType.NO) == ButtonType.YES ? 1 : 0;
                if (confirm == 1) {
                    primaryStage.setScene(loginScene);
                }
            }
        }
    }

    // ================= DATA KARYAWAN =================
    private void showDataKaryawan() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        Label title = new Label("Data Karyawan");
        title.getStyleClass().add("content-title");

        tableKaryawan = new TableView<>();
        initTableKaryawan();

        HBox form = new HBox(10);
        tfNama = new TextField();
        tfNama.setPromptText("Nama");
        tfNip = new TextField();
        tfNip.setPromptText("NIP");
        tfJabatan = new TextField();
        tfJabatan.setPromptText("Jabatan");
        tfTelp = new TextField();
        tfTelp.setPromptText("No Telp");

        Button btnTambah = new Button("Tambah");
        btnTambah.setOnAction(e -> tambahKaryawan());

        Button btnEdit = new Button("Edit");
        btnEdit.setOnAction(e -> editKaryawan());

        Button btnHapus = new Button("Hapus");
        btnHapus.setOnAction(e -> hapusKaryawan());

        form.getChildren().addAll(tfNama, tfNip, tfJabatan, tfTelp, btnTambah, btnEdit, btnHapus);

        root.getChildren().addAll(title, tableKaryawan, form);
        contentArea.getChildren().setAll(root);
        loadKaryawan();
    }

    private void initTableKaryawan() {
        TableColumn<Karyawan, String> colNama = new TableColumn<>("Nama");
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        TableColumn<Karyawan, String> colNip = new TableColumn<>("NIP");
        colNip.setCellValueFactory(new PropertyValueFactory<>("nip"));

        TableColumn<Karyawan, String> colJabatan = new TableColumn<>("Jabatan");
        colJabatan.setCellValueFactory(new PropertyValueFactory<>("jabatan"));

        TableColumn<Karyawan, String> colTelp = new TableColumn<>("No Telp");
        colTelp.setCellValueFactory(new PropertyValueFactory<>("telp"));

        tableKaryawan.getColumns().addAll(colNama, colNip, colJabatan, colTelp);
        tableKaryawan.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    private void loadKaryawan() {
        tableKaryawan.getItems().clear();
        try {
            ResultSet rs = Database.getAllKaryawan();
            while (rs.next()) {
                tableKaryawan.getItems().add(new Karyawan(
                    rs.getString("nama"),
                    rs.getString("nip"),
                    rs.getString("jabatan"),
                    rs.getString("telp")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void tambahKaryawan() {
        if (Database.tambahKaryawan(tfNama.getText(), tfNip.getText(), tfTelp.getText(), tfJabatan.getText())) {
            loadKaryawan();
            clearForm();
            new Alert(Alert.AlertType.INFORMATION, "Karyawan berhasil ditambahkan").show();
        } else {
            new Alert(Alert.AlertType.ERROR, "Gagal menambahkan karyawan").show();
        }
    }

    private void editKaryawan() {
        Karyawan selected = tableKaryawan.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (Database.updateKaryawan(selected.getNip(), tfNama.getText(), tfTelp.getText(), tfJabatan.getText())) {
                loadKaryawan();
                clearForm();
                new Alert(Alert.AlertType.INFORMATION, "Karyawan berhasil diedit").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Gagal mengedit karyawan").show();
            }
        }
    }

    private void hapusKaryawan() {
        Karyawan selected = tableKaryawan.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Hapus karyawan " + selected.getNama() + "?", ButtonType.YES, ButtonType.NO);
            if (confirm.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
                if (Database.hapusKaryawanByNIP(selected.getNip())) {
                    loadKaryawan();
                    new Alert(Alert.AlertType.INFORMATION, "Karyawan berhasil dihapus").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Gagal menghapus karyawan").show();
                }
            }
        }
    }

    private void clearForm() {
        tfNama.clear();
        tfNip.clear();
        tfJabatan.clear();
        tfTelp.clear();
    }

    // ================= ABSEN MASUK =================
    private void showAbsenMasuk() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        Label title = new Label("Absen Masuk");
        title.getStyleClass().add("content-title");

        tableAbsensi = new TableView<>();
        initTableAbsensi();

        statsPanel = new VBox();
        statsPanel.getStyleClass().add("stats-panel");

        HBox buttons = new HBox(10);
        Button btnHadir = new Button("HADIR");
        Button btnIzin = new Button("IZIN");

        btnHadir.setOnAction(e -> prosesAbsensi("MASUK", "HADIR"));
        btnIzin.setOnAction(e -> prosesAbsensi("MASUK", "IZIN"));

        buttons.getChildren().addAll(btnHadir, btnIzin);

        root.getChildren().addAll(title, tableAbsensi, statsPanel, buttons);
        contentArea.getChildren().setAll(root);
        loadKaryawanAbsensi();
    }

    private void showAbsenKeluar() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        Label title = new Label("Absen Keluar");
        title.getStyleClass().add("content-title");

        tableAbsensi = new TableView<>();
        initTableAbsensi();

        statsPanel = new VBox();
        statsPanel.getStyleClass().add("stats-panel");

        HBox buttons = new HBox(10);
        Button btnHadir = new Button("HADIR");
        Button btnIzin = new Button("IZIN");

        btnHadir.setOnAction(e -> prosesAbsensi("PULANG", "HADIR"));
        btnIzin.setOnAction(e -> prosesAbsensi("PULANG", "IZIN"));

        buttons.getChildren().addAll(btnHadir, btnIzin);

        root.getChildren().addAll(title, tableAbsensi, statsPanel, buttons);
        contentArea.getChildren().setAll(root);
        loadKaryawanAbsensi();
    }

    private void showAbsenLembur() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        Label title = new Label("Absen Lembur");
        title.getStyleClass().add("content-title");

        tableAbsensi = new TableView<>();
        initTableAbsensi();

        statsPanel = new VBox();
        statsPanel.getStyleClass().add("stats-panel");

        Button btnHadir = new Button("LEMBUR");
        btnHadir.setOnAction(e -> prosesAbsensi("LEMBUR", "LEMBUR"));

        root.getChildren().addAll(title, tableAbsensi, statsPanel, btnHadir);
        contentArea.getChildren().setAll(root);
        loadKaryawanAbsensi();
    }

    private void initTableAbsensi() {
        TableColumn<Karyawan, String> colNama = new TableColumn<>("Nama");
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        TableColumn<Karyawan, String> colNip = new TableColumn<>("NIP");
        colNip.setCellValueFactory(new PropertyValueFactory<>("nip"));

        TableColumn<Karyawan, String> colJabatan = new TableColumn<>("Jabatan");
        colJabatan.setCellValueFactory(new PropertyValueFactory<>("jabatan"));

        tableAbsensi.getColumns().addAll(colNama, colNip, colJabatan);
        tableAbsensi.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        tableAbsensi.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                updateStatsPanel(newSelection.getNip(), newSelection.getNama());
            }
        });
    }

    private void loadKaryawanAbsensi() {
        tableAbsensi.getItems().clear();
        try {
            ResultSet rs = Database.getAllKaryawan();
            while (rs.next()) {
                tableAbsensi.getItems().add(new Karyawan(
                    rs.getString("nama"),
                    rs.getString("nip"),
                    rs.getString("jabatan"),
                    rs.getString("telp")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void updateStatsPanel(String nip, String nama) {
        int hadir = Database.getTotalHadirByNIP(nip);
        int izin = Database.getTotalIzinByNIP(nip);
        int lembur = Database.getTotalLemburByNIP(nip);
        int alpha = Database.getTotalAlphaByNIP(nip);

        statsPanel.getChildren().clear();
        statsPanel.getChildren().addAll(
            new Label("👤 " + nama),
            new Label("✅ Hadir: " + hadir),
            new Label("⚠️ Izin: " + izin),
            new Label("⏰ Lembur: " + lembur),
            new Label("❌ Alpha: " + alpha)
        );
    }

    private void prosesAbsensi(String jenis, String status) {
        Karyawan selected = tableAbsensi.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Pilih karyawan!").show();
            return;
        }

        boolean success = false;
        if ("LEMBUR".equals(jenis)) {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Lembur");
            dialog.setHeaderText("Masukkan durasi lembur dalam menit:");
            dialog.showAndWait().ifPresent(minutes -> {
                try {
                    int min = Integer.parseInt(minutes);
                    TextInputDialog notesDialog = new TextInputDialog();
                    notesDialog.setTitle("Catatan Lembur");
                    notesDialog.setHeaderText("Catatan (opsional):");
                    String notes = notesDialog.showAndWait().orElse("");
                    Database.tambahAbsensi(selected.getNip(), jenis, status, min, notes);
                } catch (NumberFormatException e) {
                    new Alert(Alert.AlertType.ERROR, "Durasi tidak valid").show();
                }
            });
            success = true; // Simplified
        } else {
            success = Database.tambahAbsensi(selected.getNip(), jenis, status);
        }

        if (success) {
            new Alert(Alert.AlertType.INFORMATION, "Absensi berhasil!").show();
        } else {
            new Alert(Alert.AlertType.ERROR, "Gagal menyimpan absensi").show();
        }
    }

    // ================= LAPORAN =================
    private void showLaporan() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        Label title = new Label("Laporan Absensi");
        title.getStyleClass().add("content-title");

        TabPane tabPane = new TabPane();

        Tab tabMasuk = new Tab("Absen Masuk", createLaporanTable("MASUK"));
        Tab tabKeluar = new Tab("Absen Keluar", createLaporanTable("PULANG"));
        Tab tabLembur = new Tab("Absen Lembur", createLaporanTable("LEMBUR"));

        tabPane.getTabs().addAll(tabMasuk, tabKeluar, tabLembur);

        root.getChildren().addAll(title, tabPane);
        contentArea.getChildren().setAll(root);
    }

    private TableView<Laporan> createLaporanTable(String type) {
        TableView<Laporan> table = new TableView<>();

        TableColumn<Laporan, String> colNama = new TableColumn<>("Nama");
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        TableColumn<Laporan, String> colNip = new TableColumn<>("NIP");
        colNip.setCellValueFactory(new PropertyValueFactory<>("nip"));

        TableColumn<Laporan, String> colJabatan = new TableColumn<>("Jabatan");
        colJabatan.setCellValueFactory(new PropertyValueFactory<>("jabatan"));

        TableColumn<Laporan, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        TableColumn<Laporan, String> colWaktu = new TableColumn<>("Waktu");
        colWaktu.setCellValueFactory(new PropertyValueFactory<>("waktu"));

        table.getColumns().addAll(colNama, colNip, colJabatan, colStatus, colWaktu);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Load data
        try {
            ResultSet rs = Database.getAbsensiByType(type);
            while (rs.next()) {
                String nip = rs.getString("nip");
                table.getItems().add(new Laporan(
                    Database.getNamaKaryawanByNIP(nip),
                    nip,
                    Database.getJabatanByNIP(nip),
                    rs.getString("tipe"),
                    rs.getTimestamp("waktu").toString()
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return table;
    }

    // ================= MODEL CLASSES =================
    public static class Karyawan {
        private final SimpleStringProperty nama, nip, jabatan, telp;

        public Karyawan(String nama, String nip, String jabatan, String telp) {
            this.nama = new SimpleStringProperty(nama);
            this.nip = new SimpleStringProperty(nip);
            this.jabatan = new SimpleStringProperty(jabatan);
            this.telp = new SimpleStringProperty(telp);
        }

        public String getNama() { return nama.get(); }
        public String getNip() { return nip.get(); }
        public String getJabatan() { return jabatan.get(); }
        public String getTelp() { return telp.get(); }
    }

    public static class Laporan {
        private final SimpleStringProperty nama, nip, jabatan, status, waktu;

        public Laporan(String nama, String nip, String jabatan, String status, String waktu) {
            this.nama = new SimpleStringProperty(nama);
            this.nip = new SimpleStringProperty(nip);
            this.jabatan = new SimpleStringProperty(jabatan);
            this.status = new SimpleStringProperty(status);
            this.waktu = new SimpleStringProperty(waktu);
        }

        public String getNama() { return nama.get(); }
        public String getNip() { return nip.get(); }
        public String getJabatan() { return jabatan.get(); }
        public String getStatus() { return status.get(); }
        public String getWaktu() { return waktu.get(); }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
