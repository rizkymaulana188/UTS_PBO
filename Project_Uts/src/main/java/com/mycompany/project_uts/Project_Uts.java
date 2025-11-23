package com.mycompany.project_uts;

import java.util.ArrayList;
import java.util.Scanner;

public class Project_Uts {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Produk> katalog = new ArrayList<>();
        Transaksi transaksi = new Transaksi();

        int pilih;
        do {
            System.out.println("\n===== APLIKASI KATALOG PRODUK TOKO =====");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Tampilkan Produk");
            System.out.println("3. Cari Produk");
            System.out.println("4. Ubah Produk");
            System.out.println("5. Tambah ke Transaksi");
            System.out.println("6. Cek Status Transaksi");
            System.out.println("7. Keluar");
            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    System.out.println("1. Produk Elektronik\n2. Produk Pakaian");
                    System.out.print("Pilih jenis: ");
                    int jenis = input.nextInt(); input.nextLine();

                    System.out.print("Kode: "); String kode = input.nextLine();
                    System.out.print("Nama: "); String nama = input.nextLine();
                    System.out.print("Harga: "); double harga = input.nextDouble(); input.nextLine();

                    if (jenis == 1) {
                        System.out.print("Garansi (tahun): "); int g = input.nextInt();
                        katalog.add(new ProdukElektronik(kode, nama, harga, g));
                    } else {
                        System.out.print("Ukuran: "); String u = input.nextLine();
                        katalog.add(new ProdukPakaian(kode, nama, harga, u));
                    }
                    System.out.println("Produk berhasil ditambahkan!");
                    break;

                case 2:
                    System.out.println("\n=== Data Produk ===");
                    for (Produk p : katalog) {
                        p.tampilInfo();
                        System.out.println("------------------------------");
                    }
                    break;

                case 3:
                    System.out.print("Masukkan kode produk: ");
                    String cari = input.nextLine();
                    for (Produk p : katalog) {
                        if (p.getKode().equals(cari)) {
                            System.out.println("Produk ditemukan:");
                            p.tampilInfo();
                        }
                    }
                    break;

                case 4:
                    System.out.print("Masukkan kode produk yang ingin diubah: ");
                    String ubah = input.nextLine();
                    for (Produk p : katalog) {
                        if (p.getKode().equals(ubah)) {
                            System.out.print("Nama baru: "); p.setNama(input.nextLine());
                            System.out.print("Harga baru: "); p.setHarga(input.nextDouble());
                            System.out.println("Produk berhasil diubah!");
                        }
                    }
                    break;

                case 5:
                    System.out.print("Masukkan kode untuk ditambahkan ke transaksi: ");
                    String kodeBeli = input.nextLine();
                    for (Produk p : katalog) {
                        if (p.getKode().equals(kodeBeli)) {
                            transaksi.tambahProduk(p);
                        }
                    }
                    break;

                case 6:
                    System.out.println("Status transaksi : " + transaksi.cekStatus());
                    System.out.println("Total harga: Rp" + transaksi.totalHarga());
                    transaksi.tampilkanTransaksi();
                    break;

                case 7:
                    System.out.println("Keluar dari program...");
                    break;
            }

        } while (pilih != 7);
    }
}
