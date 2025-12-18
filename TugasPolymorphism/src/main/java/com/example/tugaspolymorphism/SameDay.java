package com.example.tugaspolymorphism;

public class SameDay extends LayananPengiriman {

    public SameDay(double berat, double jarak) {
        super(berat, jarak);
    }

    @Override
    public double hitungOngkir() {
        //rumus khusus sameday
        return 20000 + (4000 * berat) + (1200 * jarak);
    }

    @Override
    public String estimasiSampai() {
        return "6-10 jam";
    }
}
