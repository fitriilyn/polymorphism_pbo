package com.example.tugaspolymorphism;

public class Express extends LayananPengiriman {

    public Express (double berat, double jarak) {
        super(berat, jarak);
    }

    @Override
    public double hitungOngkir() {
        //rumus express
        return 10000 + (3000 * berat) + (800 * jarak);
    }

    @Override
    public String estimasiSampai() {
        return "1-2 hari";
    }
}
