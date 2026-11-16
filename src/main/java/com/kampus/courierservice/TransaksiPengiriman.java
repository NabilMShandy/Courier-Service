/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kampus.courierservice;

import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author NABIL MUHAMMAD S
 */

// Asosiasi
public class TransaksiPengiriman{

    public static void prosesKirim(Pelanggan pelanggan, Paket paket) {
        System.out.println("\n ===== INFORMASI PENGIRIMAN =====");
        System.out.println("Penerima        : " + pelanggan.getNamaPelanggan() + " | ID Pelanggan : " + pelanggan.getIdPelanggan());
        System.out.println("Paket           : " + paket.getKodeResi());
        System.out.println("Status          : Berhasil tercatat.");
        
        if(paket instanceof DapatDilacak){
            ((DapatDilacak) paket).lacakPaket(paket.getKodeResi());
        }
        
        System.out.println("======================================");
        
        try(FileWriter writeLog = new FileWriter("log_kirim.txt", true)){
            String log = "Penerima: " + pelanggan.getNamaPelanggan() + " | Item: " + paket.getKodeResi()+ "\n";
            writeLog.write(log);
            
        }
        catch(IOException e){
            System.out.println("[ERROR] Gagal Menulis log kirim ke file. " + e.getMessage());
        }
    }
}
