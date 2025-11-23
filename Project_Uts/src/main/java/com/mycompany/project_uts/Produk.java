/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_uts;

/**
 *
 * @author kyy
 */
public class Produk {
    // atribut private (enkapsulasi)
    private String kode;
    private String nama;
    private double harga;

    // constructor berparameter
    public Produk(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    // getter & setter
    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    // method tambahan
    public void tampilInfo() {
        System.out.println("Kode : " + kode + " | Nama : " + nama + " | Harga : Rp" + (int)harga);

    }
}
