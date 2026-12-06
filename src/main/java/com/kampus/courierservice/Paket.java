/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kampus.courierservice;
import java.io.Serializable;

/**
 *
 * @author NABIL MUHAMMAD S
 */

// Superclass
public abstract class Paket implements Serializable {
    private static final long serialVersionUID = 1L;

    // Encapsulation
    private String idPelanggan;
    private String tujuan;
    private int berat;
    private String resi;
    private String namaKurir;
    private String namaPaket;

    public static int paketTerdaftar = 0;

    //    Constructor
    public Paket(String idPelanggan, String tujuan, int berat, String resi, String namaKurir, String namaPaket) throws Exception {

        if (berat <= 0 || resi == null || resi.trim().isEmpty()) {
            throw new Exception("[ERROR] Terdapat kesalahan input pada berat atau resi");
        }

        setIdPenerima(idPelanggan);
        setTujuan(tujuan);
        setBerat(berat);
        setResi(resi);
        setNamaKurir(namaKurir);
        setNamaEkspedisi(namaPaket);
        paketTerdaftar++;
    }

    //    Setter
    public void setIdPenerima(String idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public void setTujuan(String tujuan) {
        this.tujuan = tujuan;
    }

    public void setBerat(int berat) throws Exception {
        if (berat <= 0) {
            throw new Exception("Berat yang dimasukkan salah!");
        } else {
            this.berat = berat;
        }
    }

    //    Setter
    public void setResi(String resi) {
        if (resi == null || resi.trim().isEmpty()) {
            throw new IllegalArgumentException("Kesalahan input resi!");
        }
        this.resi = resi;
    }

    public void setNamaKurir(String namaKurir) {
        this.namaKurir = namaKurir;
    }

    public void setNamaEkspedisi(String namaPaket) {
        this.namaPaket = namaPaket;
    }

    //    Getter
    public String getIdPelanggan() {
        return this.idPelanggan;
    }

    public String getTujuan() {
        return this.tujuan;
    }

    public int getBerat() {
        return this.berat;
    }

    public String getKodeResi() {
        return this.resi;
    }

    public String getNamaKurir() {
        return this.namaKurir;
    }

    public String getNamaEkspedisi() {
        return this.namaPaket;
    }

//    Akan dioverride
    public abstract void infoPaket();

    public abstract double hitungBiaya();

    public abstract void prosesPengiriman();

    public abstract void deskripsiLayanan();

    public String getInfoTeks(){
        return String.format("[Pelanggan] : %s | [Tujuan] : %s | [Berat] : %d | [Resi] : %s | [Nama Kurir] : %s | [Nama Paket] : %s",
            this.idPelanggan, this.tujuan, this.berat, this.resi, this.namaKurir, this.namaPaket);
    }

    public static long getSerialversionuid() {
        return serialVersionUID;
    }

    public String getResi() {
        return resi;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public static int getPaketTerdaftar() {
        return paketTerdaftar;
    }
}