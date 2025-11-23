/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_uts;

/**
 *
 * @author kyy
 */
public class ProdukElektronik extends Produk {
    private int garansi;

    public ProdukElektronik(String kode, String nama, double harga, int garansi) {
        super(kode, nama, harga);
        this.garansi = garansi;
    }

    public int getGaransi() {
        return garansi;
    }

    public void setGaransi(int garansi) {
        this.garansi = garansi;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Garansi: " + garansi + " Tahun");
    }
}

