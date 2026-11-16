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

// Entitas Mandiri - Aggregation
// Wajib implements Serializable agar bisa tersimpan ke memory
public class Pelanggan implements Serializable{
    private String idPelanggan;
    private String namaPelanggan;
    private static final long serialVersionUID = 1L;
    
    public Pelanggan(String idPelanggan, String namaPelanggan){
        this.idPelanggan = idPelanggan;
        this.namaPelanggan = namaPelanggan;
    }
    
    public String getIdPelanggan(){return this.idPelanggan;}
    public String getNamaPelanggan(){return this.namaPelanggan;}
}
