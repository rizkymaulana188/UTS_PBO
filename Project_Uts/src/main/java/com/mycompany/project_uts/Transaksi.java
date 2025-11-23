package com.mycompany.project_uts;

import java.util.ArrayList;

public class Transaksi {
    private ArrayList<Produk> listBeli = new ArrayList<>();

    public void tambahProduk(Produk p) {
        listBeli.add(p);
        System.out.println("Produk berhasil ditambahkan ke transaksi!");
    }

    public void tampilkanTransaksi() {
        System.out.println("\n=== Daftar Produk yang Dibeli ===");
        for (Produk p : listBeli) {
            p.tampilInfo();
            System.out.println("--------------------------------");
        }
    }

    public double totalHarga() {
        double total = 0;
        for (Produk p : listBeli) {
            total += p.getHarga();
        }
        return total;
    }

    public String cekStatus() {
        return listBeli.isEmpty() ? "Belum ada transaksi" : "Transaksi aktif";
    }
}
