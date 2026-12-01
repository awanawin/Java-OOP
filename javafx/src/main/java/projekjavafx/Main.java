package projekjavafx;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class Main extends Application {

    Stage stage;
    String currentUserEmail = "";
    HashMap<String, ArrayList<String>> riwayatUser = new HashMap<>(); // email -> riwayat

    DataOlahraga data = new DataOlahraga();
    DataOlahraga.bbideal ideal = new DataOlahraga().new bbideal();
    DataOlahraga.bmi bmi = new DataOlahraga().new bmi();

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("Tracking Olahraga");
        showWelcome();
        stage.show();
    }

    // ================= WELCOME =================
    void showWelcome() {
        Label title = new Label("WELCOME");
        title.setFont(Font.font("Arial", 28));
        title.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Button btn = new Button("Mulai");
        btn.setPrefWidth(120);
        btn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold;");
        btn.setOnAction(e -> showLogin());

        VBox root = new VBox(30, title, btn);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background-color: #ecf0f1;");

        stage.setScene(new Scene(root, 450, 350));
    }

    // ================= LOGIN =================
    void showLogin() {
        Label title = new Label("Login");
        title.setFont(Font.font("Arial", 22));
        title.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TextField email = new TextField();
        email.setPromptText("Email");
        email.setPrefWidth(250);

        PasswordField pass = new PasswordField();
        pass.setPromptText("Password");
        pass.setPrefWidth(250);

        Label info = new Label();
        info.setTextFill(Color.RED);

        Button login = new Button("Login");
        login.setPrefWidth(250);
        login.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;");
        login.setOnAction(e -> {
            if (Database.login(email.getText(), pass.getText())) {
                currentUserEmail = email.getText();
                if (!riwayatUser.containsKey(currentUserEmail)) {
                    riwayatUser.put(currentUserEmail, new ArrayList<>());
                }
                showDashboard();
            } else {
                info.setText("Login gagal! Cek email atau password.");
            }
        });

        VBox root = new VBox(15, title, email, pass, login, info);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #ecf0f1; -fx-border-radius: 10; -fx-background-radius: 10;");

        stage.setScene(new Scene(root, 450, 400));
    }

    // ================= DASHBOARD =================
    void showDashboard() {
        Label title = new Label("Dashboard");
        title.setFont(Font.font("Arial", 24));
        title.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        Button btnKalori = new Button("🔥 Hitung Kalori");
        Button btnIdeal = new Button("⚖️ Berat Badan Ideal");
        Button btnBMI = new Button("📊 Cek BMI");
        Button btnRiwayat = new Button("📋 Riwayat");
        Button logout = new Button("🚪 Logout");

        Button[] buttons = {btnKalori, btnIdeal, btnBMI, btnRiwayat};
        for (Button b : buttons) {
            b.setPrefSize(200, 60);
            b.setFont(Font.font("Arial", 14));
            b.setStyle("-fx-background-color: linear-gradient(#5DADE2,#3498db); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        }
        btnIdeal.setStyle("-fx-background-color: linear-gradient(#58D68D,#27ae60); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        btnBMI.setStyle("-fx-background-color: linear-gradient(#F5B041,#f39c12); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        btnRiwayat.setStyle("-fx-background-color: linear-gradient(#A569BD,#8e44ad); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        logout.setPrefSize(120, 40);
        logout.setStyle("-fx-background-color:#95a5a6; -fx-text-fill:white; -fx-font-weight:bold; -fx-background-radius: 8;");

        btnKalori.setOnAction(e -> showHitungKalori());
        btnIdeal.setOnAction(e -> showBeratIdeal());
        btnBMI.setOnAction(e -> showBMI());
        btnRiwayat.setOnAction(e -> showRiwayat());
        logout.setOnAction(e -> showLogin());

        GridPane grid = new GridPane();
        grid.setHgap(20); grid.setVgap(20); grid.setAlignment(Pos.CENTER);
        grid.add(btnKalori, 0, 0);
        grid.add(btnIdeal, 1, 0);
        grid.add(btnBMI, 0, 1);
        grid.add(btnRiwayat, 1, 1);

        VBox root = new VBox(18, title, grid, logout);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #f7fbfd; -fx-border-radius: 12; -fx-background-radius: 12;");

        stage.setScene(new Scene(root, 580, 420));
    }

    // ================= HITUNG KALORI =================
    void showHitungKalori() {
        Label title = new Label("Hitung Kalori Olahraga");
        title.setFont(Font.font("Arial", 22));
        title.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TextField olahraga = new TextField();
        olahraga.setPromptText("Jenis Olahraga");

        TextField bb = new TextField();
        bb.setPromptText("Berat Badan (kg)");

        TextField durasi = new TextField();
        durasi.setPromptText("Durasi (menit)");

        DatePicker tgl = new DatePicker(LocalDate.now());

        Label hasil = new Label();
        hasil.setFont(Font.font("Arial", 16));
        hasil.setTextFill(Color.web("#e67e22"));

        Label msg = new Label();

        Button hitung = new Button("Hitung");
        hitung.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius:8;");
        hitung.setOnAction(e -> {
            try {
                double bbVal = Double.parseDouble(bb.getText());
                double durVal = Double.parseDouble(durasi.getText());
                double MET = switch (olahraga.getText().toLowerCase()) {
                    case "lari" -> 9.8;
                    case "jalan" -> 3.5;
                    case "renang" -> 8.0;
                    default -> 5.0;
                };
                double kal = MET * bbVal * durVal / 30;
                hasil.setText("Kalori: " + String.format("%.2f", kal) + " cal");
                data.setKalori(kal);
                msg.setText("");
            } catch (Exception ex) {
                msg.setText("Input tidak valid!"); msg.setTextFill(Color.RED);
            }
        });

        Button simpan = new Button("💾 Simpan Riwayat");
        simpan.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius:8;");
        simpan.setOnAction(e -> {
            if (hasil.getText().isEmpty()) {
                msg.setText("Hitung dulu!"); msg.setTextFill(Color.RED);
            } else {
                riwayatUser.get(currentUserEmail).add(tgl.getValue() + "|" + olahraga.getText() + "|" + bb.getText() + "|" + durasi.getText() + "|" + data.getKalori());
                msg.setText("✓ Tersimpan!"); msg.setTextFill(Color.web("#27ae60"));
                olahraga.clear(); bb.clear(); durasi.clear(); hasil.setText("");
            }
        });

        Button back = new Button("⬅ Kembali");
        back.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;");
        back.setOnAction(e -> showDashboard());

        Button exit = new Button("Keluar");
        exit.setStyle("-fx-background-color:#95a5a6; -fx-text-fill:white; -fx-font-weight:bold; -fx-background-radius:8;");
        exit.setOnAction(e -> stage.close());

        VBox form = new VBox(10, olahraga, bb, durasi, tgl, hitung, simpan, msg);
        form.setPadding(new Insets(14));
        form.setStyle("-fx-background-color: white; -fx-border-radius:8; -fx-background-radius:8; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.08), 6,0,0,2);");

        VBox result = new VBox(10, new Label("Hasil"), hasil);
        result.setAlignment(Pos.TOP_CENTER);
        result.setPadding(new Insets(14));
        result.setStyle("-fx-background-color: #fff3e0; -fx-border-radius:8; -fx-background-radius:8;");

        HBox root = new HBox(18, form, result);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f6fcff;");

        HBox footer = new HBox(10, back, exit);
        footer.setAlignment(Pos.CENTER_RIGHT);
        VBox container = new VBox(12, root, footer);
        container.setPadding(new Insets(8));
        stage.setScene(new Scene(container, 620, 480));
    }

    // ================= BERAT BADAN IDEAL =================
    void showBeratIdeal() {
        Label title = new Label("Cek Berat Badan Ideal");
        title.setFont(Font.font("Arial", 22));
        title.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TextField nama = new TextField();
        nama.setPromptText("Nama");

        TextField jk = new TextField();
        jk.setPromptText("Jenis Kelamin (pria/wanita)");

        TextField tb = new TextField();
        tb.setPromptText("Tinggi Badan (cm)");

        TextField bb = new TextField();
        bb.setPromptText("Berat Badan (kg)");

        Label hasil = new Label();
        hasil.setFont(Font.font("Arial", 16));
        hasil.setTextFill(Color.web("#e67e22"));

        Button cek = new Button("Cek");
        cek.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;");
        cek.setOnAction(e -> {
            ideal.setNama(nama.getText());
            ideal.setJenisKelamin(jk.getText());
            ideal.setTinggiBadan(Double.parseDouble(tb.getText()));
            ideal.setBeratBadan(Double.parseDouble(bb.getText()));

            double bi = ideal.hitungBeratIdeal();
            hasil.setText("Berat Ideal: " + String.format("%.2f", bi) + " kg");
        });

        Button back = new Button("⬅ Kembali");
        back.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;");
        back.setOnAction(e -> showDashboard());

        Button exit = new Button("Keluar");
        exit.setStyle("-fx-background-color:#95a5a6; -fx-text-fill:white; -fx-font-weight:bold; -fx-background-radius:8;");
        exit.setOnAction(e -> stage.close());

        HBox footer = new HBox(10, back, exit);
        footer.setAlignment(Pos.CENTER_RIGHT);
        VBox root = new VBox(12, title, nama, jk, tb, bb, cek, hasil, footer);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #ecf0f1; -fx-border-radius: 10; -fx-background-radius: 10;");

        stage.setScene(new Scene(root, 520, 520));
    }

    // ================= BMI =================
    void showBMI() {
        Label title = new Label("Cek BMI");
        title.setFont(Font.font("Arial", 22));
        title.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TextField nama = new TextField();
        nama.setPromptText("Nama");

        TextField tb = new TextField();
        tb.setPromptText("Tinggi Badan (cm)");

        TextField bb = new TextField();
        bb.setPromptText("Berat Badan (kg)");

        Label hasil = new Label();
        hasil.setFont(Font.font("Arial", 16));
        hasil.setTextFill(Color.web("#e67e22"));

        Button cek = new Button("Cek BMI");
        cek.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;");
        cek.setOnAction(e -> {
            bmi.setNama(nama.getText());
            bmi.setTinggiBadan(Double.parseDouble(tb.getText()));
            bmi.setBeratBadan(Double.parseDouble(bb.getText()));

            double hasilBMI = bmi.hitungBMI();
            hasil.setText("BMI: " + String.format("%.2f", hasilBMI));
        });

        Button back = new Button("⬅ Kembali");
        back.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;");
        back.setOnAction(e -> showDashboard());

        VBox root = new VBox(12, title, nama, tb, bb, cek, hasil, back);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #ecf0f1; -fx-border-radius: 10; -fx-background-radius: 10;");

        stage.setScene(new Scene(root, 500, 500));
    }

    // ================= RIWAYAT =================
    void showRiwayat() {
        Label title = new Label("📋 Riwayat Harian");
        title.setFont(Font.font("Arial", 22));
        title.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        ArrayList<String> riwayat = riwayatUser.getOrDefault(currentUserEmail, new ArrayList<>());
        ListView<String> list = new ListView<>();
        for (int i = 0; i < riwayat.size(); i++) {
            String[] data = riwayat.get(i).split("\\|");
            list.getItems().add((i+1) + ". " + data[0] + " | " + data[1] + " | " + data[2] + "kg | " + data[3] + "min | " + String.format("%.0f", Double.parseDouble(data[4])) + "cal");
        }
        list.setPrefHeight(250);

        ComboBox<Integer> pilih = new ComboBox<>();
        for (int i = 0; i < riwayat.size(); i++) pilih.getItems().add(i);
        pilih.setPromptText("Pilih No untuk Edit/Hapus");

        TextField olahraga = new TextField();
        TextField bb = new TextField();
        TextField durasi = new TextField();
        Label kalori = new Label("Kalori: 0");
        kalori.setTextFill(Color.web("#e67e22"));

        pilih.setOnAction(e -> {
            Integer idx = pilih.getValue();
            if (idx != null) {
                String[] d = riwayat.get(idx).split("\\|");
                olahraga.setText(d[1]);
                bb.setText(d[2]);
                durasi.setText(d[3]);
                kalori.setText("Kalori: " + String.format("%.0f", Double.parseDouble(d[4])));
            }
        });

        Button hitung = new Button("Hitung Ulang");
        hitung.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white; -fx-font-weight: bold;");
        hitung.setOnAction(e -> {
            try {
                double MET = switch (olahraga.getText().toLowerCase()) {
                    case "lari" -> 9.8;
                    case "jalan" -> 3.5;
                    case "renang" -> 8.0;
                    default -> 5.0;
                };
                double kal = MET * Double.parseDouble(bb.getText()) * Double.parseDouble(durasi.getText()) / 30;
                kalori.setText("Kalori: " + String.format("%.0f", kal));
            } catch (Exception ex) {}
        });

        Label msg = new Label();
        Button update = new Button("✏️ Update");
        update.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold;");
        update.setOnAction(e -> {
            Integer idx = pilih.getValue();
            if (idx != null) {
                String kalVal = kalori.getText().replace("Kalori: ", "");
                String[] d = riwayat.get(idx).split("\\|");
                riwayat.set(idx, d[0] + "|" + olahraga.getText() + "|" + bb.getText() + "|" + durasi.getText() + "|" + kalVal);
                msg.setText("✓ Diupdate!"); msg.setTextFill(Color.web("#27ae60"));
                list.getItems().clear();
                for (int i = 0; i < riwayat.size(); i++) {
                    String[] data = riwayat.get(i).split("\\|");
                    list.getItems().add((i+1) + ". " + data[0] + " | " + data[1] + " | " + data[2] + "kg | " + data[3] + "min | " + String.format("%.0f", Double.parseDouble(data[4])) + "cal");
                }
            }
        });

        Button hapus = new Button("🗑️ Hapus");
        hapus.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;");
        hapus.setOnAction(e -> {
            Integer idx = pilih.getValue();
            if (idx != null) {
                riwayat.remove((int) idx);
                pilih.getItems().remove(idx);
                list.getItems().clear();
                for (int i = 0; i < riwayat.size(); i++) {
                    String[] data = riwayat.get(i).split("\\|");
                    list.getItems().add((i+1) + ". " + data[0] + " | " + data[1] + " | " + data[2] + "kg | " + data[3] + "min | " + String.format("%.0f", Double.parseDouble(data[4])) + "cal");
                }
                msg.setText("✓ Dihapus!");
            }
        });

        Button back = new Button("⬅ Kembali");
        back.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-weight: bold;");
        back.setOnAction(e -> showDashboard());

        VBox form = new VBox(8, pilih, olahraga, bb, durasi, kalori, hitung, update, hapus, msg);
        HBox main = new HBox(15, list, form);
        VBox root = new VBox(15, title, main, back);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #ecf0f1;");
        stage.setScene(new Scene(root, 700, 450));
    }

    public static void main(String[] args) {
        launch();
    }
}
