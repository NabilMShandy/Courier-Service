/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kampus.courierservice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.io.*;

/**
 *
 * @author NABIL MUHAMMAD S
 */
// Induk Sistem
public class SistemEkspedisi {

    private String namaEkspedisi;
    private GudangEkspedisi gudangPaketHub;
    private ArrayList<Paket> daftarPaket;
    private HashMap<String, Pelanggan> daftarPelanggan;

    public SistemEkspedisi(String namaEkspedisi) {
        this.namaEkspedisi = namaEkspedisi;

        // Composition - bergantung mutlak pada class induk
        this.gudangPaketHub = new GudangEkspedisi("NGAWI HUB", 2000, 30000);
        this.daftarPaket = new ArrayList<>();
        this.daftarPelanggan = new HashMap<>();
    }

    // SERIALIZATION MENGUBAH OBJEK MENJADI BINER KE DALAM FILE
    public void simpanFile() {
        try {
            FileOutputStream fileOutput = new FileOutputStream("data_ekspedisi.dat");
            ObjectOutputStream objectOutput = new ObjectOutputStream(fileOutput);

            // Mengubah seluruh struktur ArrayList & HashMap ke biner
            objectOutput.writeObject(this.daftarPaket);
            objectOutput.writeObject(this.daftarPelanggan);

            objectOutput.close();
            System.out.println("[SAVE SUCCESS] Seluruh data berhasil disimpan ke dalam memori");
        } catch (Exception e) {
            System.out.println("[ERROR] Gagal menyimpan data: " + e.getMessage());
        }
    }

    public void muatFile() {
        try {
            File checkFile = new File("data_ekspedisi.dat");
            if (!checkFile.exists()) {
                return;
            }

            FileInputStream fileInput = new FileInputStream(checkFile);
            ObjectInputStream outputInput = new ObjectInputStream(fileInput);

            // DESERIALIZE MENGUBAH BYTE KEMBALI MENJADI ARRAYLIST DAN HASHMAP
            this.daftarPaket = (ArrayList<Paket>) outputInput.readObject();
            this.daftarPelanggan = (HashMap<String, Pelanggan>) outputInput.readObject();

            // MENGEMBALIKAN NILAI STATIC KARENA VARIABEL STATIC TIDAK BISA DI-SERIALIZE
            Paket.paketTerdaftar = this.daftarPaket.size();

            outputInput.close();
            System.out.println("[FILE DATA LOAD] Data pada sistem berhasil dimuat dari memori.");
        } catch (Exception e) {
            System.out.println("[ERROR] Gagal memuat data: " + e.getMessage());
        }
    }

    public void bacaLogKirimFile() {
        System.out.println("\n---------- RIWAYAT LOG KIRIM ----------");
        try {
            File fileLog = new File("log_kirim.txt");

            if (!fileLog.exists()) {
                System.out.println("Belum ada riwayat log kirim.");
                return;
            }

            Scanner read = new Scanner(fileLog);

            while (read.hasNextLine()) {
                System.out.println(read.nextLine());
            }

            read.close();
        } catch (Exception e) {
            System.out.println("[ERROR] Gagal membuka file log");
        }
    }

    public void deskripsiEkspedisi() {
        System.out.println("\nEkspedisi " + this.namaEkspedisi);
        gudangPaketHub.informasiGudang();
    }

    public void tambahPaket(Paket pa) {
        daftarPaket.add(pa);
        System.out.println("Berhasil menambahkan paket." + "(Total Paket: " + daftarPaket.size() + ")");
    }

    public void tambahPelanggan(Pelanggan pe) {
        daftarPelanggan.put(pe.getIdPelanggan(), pe);
        System.out.println("Pelanggan berhasil ditambahkan!");
    }

    public void lihatSemuaPaket() {
        if (daftarPaket.isEmpty()) {
            System.out.println("\nBelum ada paket ditambahkan.\n");
        } else {
            for (int i = 0; i < daftarPaket.size(); i++) {
                System.out.println((i + 1) + ". ");
                daftarPaket.get(i).infoPaket();
            }
        }
    }

    public void cariPaket(String resi) throws Exception {
        System.out.println("Mencari paket dengan kode resi: " + resi);

        boolean ketemu = false;

        for (int i = 0; i < daftarPaket.size(); i++) {
            if (daftarPaket.get(i).getKodeResi().equalsIgnoreCase(resi)) {
                System.out.println("Paket dengan tujuan " + resi + " Ditemukan!");
                daftarPaket.get(i).infoPaket();
                ketemu = true;
            }
        }
        if (!ketemu) {
            throw new PaketTidakDitemukanException("Paket dengan kode resi " + resi + " tidak ditemukan pada sistem!");
        }
    }

    public void cariPelanggan(String idPelanggan) {
        if (daftarPelanggan.containsKey(idPelanggan)) {
            System.out.println("ID ditemukan. -> [Nama: " + daftarPelanggan.get(idPelanggan).getNamaPelanggan() + "]");
        } else {
            System.out.println("Pelanggan tidak terdaftar.");
        }
    }

    public void lihatSemuaPelanggan() {
        System.out.println("Total pelanggan: " + daftarPelanggan.size());

        for (Pelanggan pe : daftarPelanggan.values()) {
            System.out.println("ID Pelanggan: " + pe.getIdPelanggan() + " | Nama: " + pe.getNamaPelanggan());
        }
    }

    public Pelanggan getPelanggan(String id) {
        return daftarPelanggan.get(id);
    }

    public Paket getPaket(int i) {
        return daftarPaket.get(i);
    }

    public int getJumlahPaket() {
        return daftarPaket.size();
    }

    public String getNamaEkspedisi() {
        return this.namaEkspedisi;
    }

    public int getJumlahPelanggan() {
        return this.daftarPelanggan.size();
    }

    // Mengembalikan seluruh daftar paket sebagai string di GUI
    public String getSemuaDaftarPaket() {
        if (daftarPaket.isEmpty()) {
            return "Belum ada paket yang tercatat di sistem.";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < daftarPaket.size(); i++) {
            sb.append(i + 1).append(". ").append(daftarPaket.get(i).getInfoTeks()).append("\n");
        }
        return sb.toString();
    }

    // Pencarian real-time (live search) untuk key event di GUI
    public String cariKoleksiLiveTeks(String kataKunci) {
        if (kataKunci == null || kataKunci.trim().isEmpty()) {
            return getSemuaDaftarPaket();
        }

        StringBuilder sb = new StringBuilder();
        int nomor = 1;

        for (Paket k : daftarPaket) {
            if (k.getIdPelanggan().toLowerCase().contains(kataKunci.trim().toLowerCase())) {
                sb.append(nomor++).append(". ").append(k.getInfoTeks()).append("\n");
            }
        }

        if (sb.length() == 0) {
            return "Tidak ada koleksi yang cocok dengan kata kunci: \"" + kataKunci + "\"";
        }
        return sb.toString();
    }
}