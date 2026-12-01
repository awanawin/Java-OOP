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

public class AbsensiFX extends Application {

    private ListView<String> listKaryawan = new ListView<>();
    private TableView<Riwayat> tableRiwayat = new TableView<>();

    private TextField tfNip = new TextField();
    private TextField tfNama = new TextField();
    private TextField tfTelp = new TextField();
    private TextField tfJabatan = new TextField();

    @Override
    public void start(Stage stage) {
        showLogin(stage);
    }

    // ================= LOGIN =================
    private void showLogin(Stage stage) {

        ImageView logo = new ImageView(
                new Image("file:logo.png", 150, 150, true, true)
        );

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
            if (Database.loginAdmin(tfEmail.getText(), CryptoUtil.encrypt(pwd))) {
                showDashboard(stage);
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

        Scene scene = new Scene(root, 400, 520);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("Login Absensi");
        stage.show();
    }

    // ================= DASHBOARD =================
    private void showDashboard(Stage stage) {

        initTable();
        loadKaryawan();

        listKaryawan.setOnMouseClicked(e -> loadRiwayat());

        tfNip.setDisable(true);

        Button update = new Button("UPDATE");
        update.setOnAction(e -> Database.updateKaryawan(
                tfNip.getText(),
                tfNama.getText(),
                tfTelp.getText(),
                tfJabatan.getText()
        ));

        Button masuk = new Button("MASUK");
        Button pulang = new Button("PULANG");
        Button lembur = new Button("LEMBUR");

        masuk.setOnAction(e -> insert("MASUK"));
        pulang.setOnAction(e -> insert("PULANG"));
        lembur.setOnAction(e -> insert("LEMBUR"));

        Label lblKaryawan = new Label("Karyawan");
        lblKaryawan.getStyleClass().add("label");

        listKaryawan.getStyleClass().add("list-view");

        tfNip.getStyleClass().add("text-field");
        tfNama.getStyleClass().add("text-field");
        tfTelp.getStyleClass().add("text-field");
        tfJabatan.getStyleClass().add("text-field");

        update.getStyleClass().add("button");
        update.getStyleClass().add("update-button");

        VBox kiri = new VBox(10,
                lblKaryawan,
                listKaryawan,
                tfNip, tfNama, tfTelp, tfJabatan,
                update
        );
        kiri.getStyleClass().add("panel");

        Label lblRiwayat = new Label("Riwayat");
        lblRiwayat.getStyleClass().add("label");

        tableRiwayat.getStyleClass().add("table-view");

        masuk.getStyleClass().add("button");
        pulang.getStyleClass().add("button");
        lembur.getStyleClass().add("button");

        HBox actionButtons = new HBox(10, masuk, pulang, lembur);
        actionButtons.getStyleClass().add("action-buttons");

        VBox tengah = new VBox(10,
                lblRiwayat,
                tableRiwayat,
                actionButtons
        );
        tengah.getStyleClass().add("panel");

        BorderPane root = new BorderPane();
        root.getStyleClass().add("dashboard-root");
        root.setLeft(kiri);
        root.setCenter(tengah);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 900, 600);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("Dashboard Absensi");
    }

    private void loadKaryawan() {
        try {
            listKaryawan.getItems().clear();
            ResultSet rs = Database.getKaryawan();
            while (rs.next()) {
                listKaryawan.getItems().add(
                        rs.getString("nip") + " - " + rs.getString("nama")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadRiwayat() {
        try {
            tableRiwayat.getItems().clear();
            String nip = listKaryawan.getSelectionModel().getSelectedItem().split(" - ")[0];
            tfNip.setText(nip);

            ResultSet rs = Database.getRiwayatByNIP(nip);
            while (rs.next()) {
                tableRiwayat.getItems().add(
                        new Riwayat(
                                rs.getString("jenis"),
                                rs.getString("tipe"),
                                rs.getTimestamp("waktu").toString()
                        )
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void insert(String tipe) {
        Database.insertAbsensi(tfNip.getText(), tipe, "HADIR");
        loadRiwayat();
    }

    private void initTable() {
        TableColumn<Riwayat, String> c1 = new TableColumn<>("Tipe");
        TableColumn<Riwayat, String> c2 = new TableColumn<>("Status");
        TableColumn<Riwayat, String> c3 = new TableColumn<>("Waktu");

        c1.setCellValueFactory(new PropertyValueFactory<>("tipe"));
        c2.setCellValueFactory(new PropertyValueFactory<>("status"));
        c3.setCellValueFactory(new PropertyValueFactory<>("waktu"));

        tableRiwayat.getColumns().addAll(c1, c2, c3);
        tableRiwayat.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    public static class Riwayat {
        private final SimpleStringProperty tipe;
        private final SimpleStringProperty status;
        private final SimpleStringProperty waktu;

        public Riwayat(String t, String s, String w) {
            tipe = new SimpleStringProperty(t);
            status = new SimpleStringProperty(s);
            waktu = new SimpleStringProperty(w);
        }

        public String getTipe() { return tipe.get(); }
        public String getStatus() { return status.get(); }
        public String getWaktu() { return waktu.get(); }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
