package com.example.tugaspolymorphism;

public class Reguler extends LayananPengiriman {

    public Reguler (double berat, double jarak) {
        super(berat, jarak);
    }

    @Override
    public double hitungOngkir() {
        //rumus reguler
        return 5000 + (2000 * berat) + (500 * jarak);
    }

    @Override
    public String estimasiSampai() {
        return "3-5 hari";
    }
}
