/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.kampus.courierservice;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.control.*;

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
    private Scene sceneDashboard;

    // Komponen Dashboard
    private Label lblAdminEkspedisi;
    private Label lblStat;
    private Label lblStatusBar;
    private TextArea taDaftarPaket;
    private TextField tfCariPaket;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        // Inisialisasi objek & muat data biner
        ngawiHub = new SistemEkspedisi("NGAWI HUB");
        ngawiHub.deskripsiEkspedisi();
        ngawiHub.muatFile();

        // Bangun dua scene berbeda
        sceneLogin = buatSceneLogin();
        sceneDashboard = buatSceneDashboard();

        // 1. Pengaturan Stage (Window)
        primaryStage.setTitle("NGAWI HUB - LOGIN ADMINISTRATOR");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.centerOnScreen();

        // Otomatis simpan data (Serialization) ketika di close
        primaryStage.setOnCloseRequest(event -> {
            ngawiHub.simpanFile();
            System.out.println("Data tersimpan, aplikasi ditutup.");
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

            if (user.equals("admin") && pass.equals("676767")) {
                lblAdminEkspedisi.setText("Admin:" + user);
                perbaruiTampilanPaket();

                lblStatusBar.setText("Berhasil login sebagai " + user + ". ");

                // Berpindah SCENE pada Stage yang sama
                primaryStage.setTitle("Ngawi Hub - Dashboard Utama");
                primaryStage.setScene(sceneDashboard);
                primaryStage.setResizable(true);
                primaryStage.setMinWidth(820);
                primaryStage.setMinHeight(540);
                primaryStage.centerOnScreen();

                tfUsername.clear();
                pfPass.clear();
                lblInfoLogin.setText("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
            } else {
                lblInfoLogin.setText("Gagal login. Gunakan 'admin' sebagai username dan '676767' sebagai password");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #dc2626");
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

    private Scene buatSceneDashboard(){
        
        // LAYOUT 4: BorderPane sebagai kerangka utama aplikasi
        BorderPane rootDashboard = new BorderPane();
        
        // TOP -> Header / Navbar (HBox)
        HBox navbar = new HBox(20);
        navbar.setPadding(new Insets(12, 20, 12, 20));
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setStyle("-fx-background-color: #12cfcf;");

        Label lblAppTitle = new Label("NGAWI HUB - DASHBOARD");
        lblAppTitle.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        
        // Spacer
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        lblAdminEkspedisi = new Label("ADMIN: -");
        lblAdminEkspedisi.setStyle("-fx-text-fill: #e2e8f0; -fx-font-size: 13px;");
        
        Button btnLogout = new Button("Logout");
        btnLogout.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white; -fx-font-weight: bold;");
        
        navbar.getChildren().addAll(lblAppTitle, spacer, lblAdminEkspedisi, btnLogout);
        rootDashboard.setTop(navbar);

        // LEFT
        VBox sidebar = new VBox(12);
        sidebar.setPadding(new Insets(15));
        sidebar.setPrefWidth(210);
        sidebar.setStyle("-fx-background-color: #e9eef5; -fx-border-color: #cbd5e1; -fx-border-width: 0 1 0 0;");
    
        Label lblMenu = new Label("PANEL KONTROL");
        lblMenu.setStyle("-fx-font-weight: bold; -fx-text-fill: #1f3a5f");

        lblStat = new Label();
        lblStat.setStyle("-fx-font-size: 12px; -fx-text-fill: #334155");
    
        Button btnSimpanFile = new Button("Simpan data (.dat)");
        btnSimpanFile.setMaxWidth(Double.MAX_VALUE);

        Button btnRefresh = new Button("Muat Ulang Daftar");

        btnRefresh.setMaxWidth(Double.MAX_VALUE);

        Label lblHintMouse = new Label("TIPS: Klik ganda area daftar paket");
        lblHintMouse.setWrapText(true);
        lblHintMouse.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b;");
    
        sidebar.getChildren().addAll(lblMenu, lblStat, btnSimpanFile, btnRefresh, lblHintMouse);

        rootDashboard.setLeft(sidebar);
        
        // A. Form tambah paket
        Label lblFormHeader = new Label("Tambah Paket Baru");
        lblFormHeader.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #1f3a5f;");
    
        GridPane gridKoleksi = new GridPane();
        gridKoleksi.setHgap(12);
        gridKoleksi.setVgap(10);

        // Control 5 (Additional): ComboBox
        ComboBox<String> cbJenis = new ComboBox<>();
        cbJenis.getItems().addAll("Paket Reguler", "Paket Express", "Paket Same Day", "Paket Internasional");
        cbJenis.setValue("Paket Reguler");
        cbJenis.setPrefWidth(210);
   
        TextField tfIdPelanggan = new TextField();
        tfIdPelanggan.setPromptText("P001");
        tfIdPelanggan.setPrefWidth(250);

        TextField tfTujuan = new TextField();
        tfTujuan.setPromptText("Contoh : Bandar Lampung");
        
        TextField tfBerat = new TextField();
        tfBerat.setPromptText("Contoh : 24 (Dalam Kg)");

        TextField tfResi = new TextField();
        tfResi.setPromptText("Contoh : a123xc (Tidak boleh kosong!)");

        TextField tfNamaKurir = new TextField();
        tfNamaKurir.setPromptText("Contoh : Budi");

        TextField tfNamaPaket = new TextField();
        tfNamaPaket.setPromptText("Contoh : Asus ROG Strix");

        Label lblKhusus = new Label("Estimasi Hari");
        TextField tfKhusus = new TextField();
        tfKhusus.setPromptText("Masukkan atribut khusus");

        CheckBox cbSatuKota = new CheckBox("Satu kota (khusus Same Day)");

        Button btnTambah = new Button("Tambah Paket");
        btnTambah.setStyle("-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold;");
        
        gridKoleksi.add(new Label("Jenis Paket: "), 0, 0);
        gridKoleksi.add(cbJenis, 1, 0);

        gridKoleksi.add(new Label("Id Pelanggan:"), 0, 1);
        gridKoleksi.add(tfIdPelanggan, 1, 1);

        gridKoleksi.add(new Label("Tujuan:"), 0, 2);
        gridKoleksi.add(tfTujuan, 1, 2);

        gridKoleksi.add(new Label("Berat (Kg):"), 0, 3);
        gridKoleksi.add(tfBerat, 1, 3);

        gridKoleksi.add(new Label("Resi:"), 0, 4);
        gridKoleksi.add(tfResi, 1, 4);

        gridKoleksi.add(new Label("Nama Kurir:"), 0, 5);
        gridKoleksi.add(tfNamaKurir, 1, 5);

        gridKoleksi.add(new Label("Nama Paket:"), 0, 6);
        gridKoleksi.add(tfNamaPaket, 1, 6);

        gridKoleksi.add(lblKhusus, 0, 7);
        gridKoleksi.add(tfKhusus, 1, 7);
        gridKoleksi.add(cbSatuKota, 1, 8);
        gridKoleksi.add(btnTambah, 1, 9);

        // Bagian B: Bar Pencarian (HBox) + Daftar Paket
        HBox barCari = new HBox(10);
        barCari.setAlignment(Pos.CENTER_LEFT);
        tfCariPaket = new TextField();
        tfCariPaket.setPromptText("Ketik Id Pelanggan untuk Live Search");
        HBox.setHgrow(tfCariPaket, Priority.ALWAYS);
        barCari.getChildren().addAll(new Label("Cari Paket: "), tfCariPaket);

        // Control 6 (Tambahan): TextArea untuk menampilkan daftar paket
        taDaftarPaket = new TextArea();
        taDaftarPaket.setEditable(false);
        taDaftarPaket.setPrefWidth(700);
        taDaftarPaket.setPrefHeight(350);
        taDaftarPaket.setStyle("-fx-font-family: 'DM Sans'; -fx-font-size: 12px;");
        VBox.setVgrow(taDaftarPaket, Priority.ALWAYS);

        VBox mainContent = new VBox(10);
        mainContent.setPadding(new Insets(15));
        mainContent.getChildren().addAll(lblFormHeader, gridKoleksi, barCari, taDaftarPaket);
        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        rootDashboard.setCenter(mainContent);

        // Bottom : Status Bar (HBox)
        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(8, 15, 8, 15));
        statusBar.setStyle("-fx-background-color: #f1f5f9; -fx-border-color: #cbd5e1; -fx-border-width: 1 0 0 0");
        lblStatusBar = new Label("Siap digunakan");
        lblStatusBar.setStyle("-fx-font-size: 12px; -fx-text-fill: #334155;");
        statusBar.getChildren().add(lblStatusBar);
        rootDashboard.setBottom(statusBar);

        // Variasi Event Dasar di Dashboard
        
        // 1. Action Event: Mengubah label atribut khusus saat jenis koleksi dipilih
        cbJenis.setOnAction(event -> {

            String jenis = cbJenis.getValue();
            
            if("Paket Reguler".equals(jenis)){
                lblKhusus.setText("Estimasi Hari:");
                tfKhusus.setPromptText("Contoh: 3)");
            }
            else if("Paket Express".equals(jenis)){
                lblKhusus.setText("Estimasi Jam");
                tfKhusus.setPromptText("Contoh: 4");
            }
            else if("Paket Same Day".equals(jenis)){
                lblKhusus.setText("Jarak Ekspedisi:");
                tfKhusus.setPromptText("Contoh 23 (dalam km)");
            }
            else{
                lblKhusus.setText("Biaya Cukai (dalam Rupiah)");
                tfKhusus.setPromptText("Contoh: 635000");
            }

        });

        // 2. Action Event : Menambahkan objek Paket ke Sistem Ekspedisi
        btnTambah.setOnAction(event -> {
            try {
                String jenis = cbJenis.getValue();
                String idPelanggan = tfIdPelanggan.getText().trim();
                String tujuan = tfTujuan.getText().trim();
                int berat = Integer.parseInt(tfBerat.getText().trim());
                String resi = tfResi.getText().trim();
                String namaKurir = tfNamaKurir.getText().trim();
                String namaPaket = tfNamaPaket.getText().trim();

                if(idPelanggan.isEmpty() || tujuan.isEmpty() || 
                    tfBerat.getText().trim().isEmpty() || resi.isEmpty() || namaKurir.isEmpty() || namaPaket.isEmpty()
                    || tfKhusus.getText().trim().isEmpty()){

                    lblStatusBar.setText("Gagal: Semua kolom wajib diisi!");
                    return;                
                }

                if(jenis.equals("Paket Reguler")){
                    int estimasiHari = Integer.parseInt(tfKhusus.getText().trim());
                    ngawiHub.tambahPaket(new PaketReguler(idPelanggan, tujuan, berat, resi, namaKurir, namaPaket, estimasiHari));
                }
                else if(jenis.equals("Paket Express")){
                    int estimasiJam = Integer.parseInt(tfKhusus.getText().trim());
                    ngawiHub.tambahPaket(new PaketExpress(idPelanggan, tujuan, berat, resi, namaKurir, namaPaket, estimasiJam));
                }
                else if(jenis.equals("Paket Same Day")){
                    int jarakEkspedisi = Integer.parseInt(tfKhusus.getText().trim());
                    boolean satuKota = Boolean.parseBoolean(tfKhusus.getText().trim());

                    ngawiHub.tambahPaket(new PaketSameDay(idPelanggan, tujuan, berat, resi, namaKurir, namaPaket, jarakEkspedisi, satuKota));
                }
                else{
                    int biayaCukai = Integer.parseInt(tfKhusus.getText().trim());
                    ngawiHub.tambahPaket(new PaketInternasional(idPelanggan, tujuan, berat, resi, namaKurir, namaPaket, biayaCukai));
                }

                tfIdPelanggan.clear();
                tfTujuan.clear();
                tfResi.clear();
                tfNamaKurir.clear();
                tfNamaPaket.clear();
                cbSatuKota.setSelected(false);
                tfBerat.clear();
                tfKhusus.clear();

                perbaruiTampilanPaket();
                lblStatusBar.setText("Paket baru berhasil ditambahkan : \"" + namaPaket + "\"");

            } 
            catch (NumberFormatException e) {
                lblStatusBar.setText("[Error] kesalahan input : " + e.getMessage());
            }
            catch(Exception e){
                lblStatusBar.setText("Error: " + e.getMessage());
            }
        });

        // 3. ActionEvent : Simpan data ke file .dat (Serialization) & refresh
        btnSimpanFile.setOnAction(event -> {
            ngawiHub.simpanFile();
            lblStatusBar.setText("Data paket & pelanggan berhasil disimpan ke data_ekspedisi.dat");
        });

        btnRefresh.setOnAction(event -> {
            tfCariPaket.clear();
            perbaruiTampilanPaket();
            lblStatusBar.setText("Daftar Paket berhasil di load ulang.");
        });

        // 4. ActionEvent: Logout -> Kembali ke Scene 1 (Login)
        btnLogout.setOnAction(event -> {
            ngawiHub.simpanFile();
            primaryStage.setTitle("NGAWI HUB - Login Admin");
            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);
            primaryStage.setMinWidth(420);
            primaryStage.setMinHeight(300);
            primaryStage.setWidth(420);
            primaryStage.setHeight(330);
            primaryStage.centerOnScreen();
        });

        // 5. KeyEvent : Live Search setiap kali pengguna mengetik di kolom pencarian
        tfCariPaket.setOnKeyReleased(event -> {
            String kataKunci = tfCariPaket.getText();
            taDaftarPaket.setText(ngawiHub.cariKoleksiLiveTeks(kataKunci));
        });
        
        perbaruiTampilanPaket();
        return new Scene(rootDashboard, 860, 560);
    }

    private void perbaruiTampilanPaket(){
        taDaftarPaket.setText(ngawiHub.getSemuaDaftarPaket());
        lblStat.setText(
            "Nama : " + ngawiHub.getNamaEkspedisi() + "\n"
            + "Total Paket : " + ngawiHub.getJumlahPaket() + "\n"
            + "Total Pelanggan : " + ngawiHub.getJumlahPelanggan()
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}