package com.mycompany.project_uts;


public class ProdukPakaian extends Produk {
    private String ukuran;

    public ProdukPakaian(String kode, String nama, double harga, String ukuran) {
        super(kode, nama, harga);
        this.ukuran = ukuran;
    }

    public String getUkuran() {
        return ukuran;
    }

    public void setUkuran(String ukuran) {
        this.ukuran = ukuran;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Ukuran: " + ukuran);
    }
}
