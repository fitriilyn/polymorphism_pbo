package com.example.tugaspolymorphism;

public abstract class LayananPengiriman {
    protected double berat;
    protected double jarak;

    public LayananPengiriman (double berat, double jarak) {
        this.berat = berat;
        this.jarak = jarak;
    }

    public abstract double hitungOngkir();

    public abstract String estimasiSampai();

    public void tampilkanStruk() {
        System.out.println("=====Rincian Pengiriman=====");
        System.out.println("Jenis Layanan   : " + this.getClass().getSimpleName());
        System.out.println("Berat Paket     : " + berat + "kg");
        System.out.println("Jarak           : " + jarak + "km");
        System.out.println("Total Ongkir    : " + hitungOngkir());
        System.out.println("Estimasi        : " + estimasiSampai());
        System.out.println("==============================================");
    }
}
