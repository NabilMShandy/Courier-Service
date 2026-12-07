/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.kampus.courierservice;

import java.io.IOException;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/**
 *
 * @author NABIL MUHAMMAD S
 */

public class CourierService extends Application {

    // Model utama dari kode sebelumnya
    private SistemEkspedisi ngawiHub;

    // Panggil stage
    private Stage primaryStage;
    private Scene sceneLogin;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        // Inisialisasi objek & muat data biner
        ngawiHub = new SistemEkspedisi("NGAWI HUB");
        ngawiHub.deskripsiEkspedisi();
        ngawiHub.muatFile();

        // Bangun dua scene berbeda
        sceneLogin = buatSceneLogin();
  

        // 1. Pengaturan Stage (Window)
        primaryStage.setTitle("NGAWI HUB - LOGIN ADMINISTRATOR");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.centerOnScreen();

        // 2. Window Event : Konfirmasi & otomatis simpan data (Serialization) ketika tombol X diklik
        primaryStage.setOnCloseRequest(event -> {
            boolean setujuKeluar = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Keluar", "Simpan & Tutup Aplikasi", "Apakah yakin keluar? data akan disimpan otomatis"
            );
            if(setujuKeluar){
                ngawiHub.simpanFile();
                System.out.println("Data tersimpan, aplikasi ditutup.");
            }
            else
                {
                // Membatalkan penutupan jendela jika klik Cancel
                event.consume();
            }
        });

        primaryStage.show();
    }

    private Scene buatSceneLogin() {

        // 1. VBOX sebagai wadah vertikal utama halaman login
        VBox rootLogin = new VBox(20);
        rootLogin.setPadding(new Insets(35));
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setStyle("-fx-background-color: #c0922871;");

        // Control 1: Label
        Label lblJudul = new Label("NGAWI HUB");
        lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #768aff;");
        Label lblSubJudul = new Label("Login menggunakan akun admin (username: admin / pass: 676767)");
        lblSubJudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #2e412c;");

        // Layout 2: GridPane untuk menyusun form input berpasangan (Baris & Kolom)
        GridPane gridForm = new GridPane();
        gridForm.setHgap(20);
        gridForm.setVgap(20);
        gridForm.setAlignment(Pos.CENTER);

        Label lblUser = new Label("Username:");

        // Control 2: TextField
        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        tfUsername.setPrefWidth(225);

        Label lblPass = new Label("Password:");
        // Control 3: PasswordField (menyamarkan karakter)
        PasswordField pfPass = new PasswordField();
        pfPass.setPromptText("Masukkan password....");
        pfPass.setPrefWidth(210);

        gridForm.add(lblUser, 0, 0);
        gridForm.add(tfUsername, 1, 0);
        gridForm.add(lblPass, 0, 1);
        gridForm.add(pfPass, 1, 1);

        // Label umpan balik status login
        Label lblInfoLogin = new Label("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
        lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #2e4692;");

        // Control 4: Button
        Button btnLogin = new Button("Masuk");
        btnLogin.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold;");
        btnLogin.setPrefWidth(100);

        Button btnReset = new Button("Reset");
        btnReset.setStyle("-fx-background-color: #e2e8f0; -fx-text-fill: #1e293b;");
        btnReset.setPrefWidth(100);

        // Layout 3: HBox untuk menyusu tombol secara horizontal
        HBox boxTombol = new HBox(10, btnLogin, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        rootLogin.getChildren().addAll(lblJudul, lblSubJudul, gridForm, boxTombol, lblInfoLogin);
        Scene scene = new Scene(rootLogin, 420, 300);

        // Variasi event

        // Logika aksi login dipakai ulang oleh Button & PasswordField
        Runnable aksiLogin = () -> {
            String user = tfUsername.getText().trim();
            String pass = pfPass.getText();

            if(user.isEmpty() || pass.isEmpty()){
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Kosong",
                    "Username dan Password wajib diisi terlebih dahulu."
                );
                return;
            }

            if(user.equals("admin") && pass.equals("676767")){
                
                // Memuat Scene 2 dari file FXML
                bukaDashboardFXML(user);

                tfUsername.clear();
                pfPass.clear();
                lblInfoLogin.setText("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
            }
            else{
                lblInfoLogin.setText("Gagal login. Gunakan 'admin' sebagai username dan '676767' sebagai password");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #dc2626;");
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Login Gagal",
                    "Autentikasi Ditolak", "Gunakan 'admin' sebagai username dan '676767' sebagai password."
                );
            }
        };

        // 1. ActionEvent (klik tombol & tekan Enter pada PasswordField)
        btnLogin.setOnAction(event -> aksiLogin.run());
        pfPass.setOnAction(event -> aksiLogin.run());
        btnReset.setOnAction(event -> {
            tfUsername.clear();
            pfPass.clear();
            lblInfoLogin.setText("Form login telah dibersihkan.");
            lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666");
        });

        // 2. MouseEvent (Efek Hover saat kursor masuk & keluar tombol)
        btnLogin.setOnMouseEntered(event -> btnLogin
                .setStyle("-fx-background-color: #1d4e82; -fx-text-fill: white; -fx-font-weight: bold;"));
                
        btnLogin.setOnMouseExited(event -> btnLogin
                .setStyle("-fx-background-color: #81bbfa; -fx-text-fill: white; -fx-font-weight: bold;"));

        // 3, KeyEvent (Shortcut tombol ESC pada keyboard untuk mereset input)
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                tfUsername.clear();
                pfPass.clear();
                lblInfoLogin.setText("Shortcut [ESC] ditekan. Input direset.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #0284c7;");
            }
        });

        return scene;
    }

    // Pengganti buatSceneDashboard()
    private void bukaDashboardFXML(String namaAdmin){
        try {
            URL lokasiFxml = getClass().getResource("/com/kampus/courierservice/DashboardView.fxml");
            if(lokasiFxml == null){
                throw new IOException("File DashboardView.fxml tidak ditemukan di folder!");
            }
            FXMLLoader loader = new FXMLLoader(lokasiFxml);
            Parent rootDashboard = loader.load();

            // Hubungkan model SistemEkspedisi & aksi logout ke DashboardController
            DashboardController controller = loader.getController();

            controller.initData(ngawiHub, namaAdmin, () -> {
                primaryStage.setTitle("NGAWI HUB - LOGIN ADMINISTRATOR");
                primaryStage.setScene(sceneLogin);
                primaryStage.setResizable(false);
                primaryStage.setWidth(420);
                primaryStage.setHeight(320);
                primaryStage.centerOnScreen();
            });

            Scene sceneDashboard = new Scene(rootDashboard, 980, 600);

            // Shortcut Ctrl + S pada dashboard untuk menyimpan data ke .dat
            sceneDashboard.setOnKeyPressed(event -> {
                if(event.isControlDown() && event.getCode() == KeyCode.S){
                    controller.handleSimpanData();
                }
            });

            primaryStage.setTitle(ngawiHub.getNamaEkspedisi() + " - Dashboard Utama");
            primaryStage.setScene(sceneDashboard);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(900);
            primaryStage.setMinHeight(620);
            primaryStage.centerOnScreen();

        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Memuat FXML",
                "Gagal Membuka Dashboard", "Terjadi kesalahan saat memuat DashboardView.fxml:\n" + e.getMessage());
                e.printStackTrace();
        }
        catch(Exception e){
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem", 
                "Error Tidak Terduga" + e.getMessage());
                e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}