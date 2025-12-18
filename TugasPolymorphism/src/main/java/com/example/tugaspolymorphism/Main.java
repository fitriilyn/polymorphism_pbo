package com.example.tugaspolymorphism;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner scan = new Scanner(System.in);

       //input data
        System.out.println("Berat (kg) : ");
        double berat = scan.nextDouble();
        System.out.println("Jarak (km) : ");
        double jarak = scan.nextDouble();

        //pilih layanan
        System.out.println("Pilih: 1.Reguler 2.Express 3.SameDay");
        int pilih = scan.nextInt();

        LayananPengiriman layanan = null;

        switch (pilih) {
            case 1 -> layanan = new Reguler(berat, jarak);
            case 2 -> layanan = new Express(berat, jarak);
            case 3 -> layanan = new SameDay(berat, jarak);
            default -> System.out.println("Pilihan Salah!!");
        }

        //cetak hasil
        if (layanan != null) {
            layanan.tampilkanStruk();
        }
    }
}
