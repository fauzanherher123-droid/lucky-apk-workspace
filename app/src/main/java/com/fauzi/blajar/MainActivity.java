package com.fauzi.blajar;

import java.util.Random;
import java.util.Scanner;

public class TebakPolaLabirin {
    private static final int TARGET_RUANGAN = 8;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int energi = 100;
        int ruangan = 1;
        int skor = 0;

        System.out.println("=== TEBAK POLA LABIRIN ===");
        System.out.println("Tebak jalur aman (KIRI, TENGAH, atau KANAN) sampai Ruangan " + TARGET_RUANGAN + "!");
        System.out.println("Gunakan petunjuk gema agar energi tidak cepat habis.\n");

        while (ruangan <= TARGET_RUANGAN && energi > 0) {
            int jalurAman = random.nextInt(3); // 0 = KIRI, 1 = TENGAH, 2 = KANAN
            int jalurJebakan = (jalurAman + 1 + random.nextInt(2)) % 3;

            System.out.println("--- Ruangan " + ruangan + " | Energi: " + energi + " | Skor: " + skor + " ---");
            System.out.println("Petunjuk gema: " + beriPetunjukGema(jalurAman, jalurJebakan, random));
            System.out.println("1. KIRI");
            System.out.println("2. TENGAH");
            System.out.println("3. KANAN");
            System.out.print("Pilih jalur (1/2/3): ");

            String input = scanner.nextLine().trim();
            int pilihan;
            if (input.equals("1")) {
                pilihan = 0;
            } else if (input.equals("2")) {
                pilihan = 1;
            } else if (input.equals("3")) {
                pilihan = 2;
            } else {
                System.out.println("Input tidak valid! Pilih 1, 2, atau 3.\n");
                continue;
            }

            energi -= 10;

            if (pilihan == jalurAman) {
                int bonus = 25 + (ruangan * 5);
                skor += bonus;
                System.out.println("Jalur aman! Kamu melangkah maju (+" + bonus + " skor, -10 energi).\n");
                ruangan++;
            } else if (pilihan == jalurJebakan) {
                energi = Math.max(0, energi - 20);
                skor = Math.max(0, skor - 10);
                System.out.println("Jebakan! Lantai runtuh dan menguras energimu (-30 total energi, -10 skor).\n");
            } else {
                energi = Math.max(0, energi - 5);
                System.out.println("Jalan buntu! Kamu harus memutar balik (-15 total energi).\n");
            }
        }

        System.out.println("=== PERMAINAN SELESAI ===");
        if (ruangan > TARGET_RUANGAN && energi > 0) {
            System.out.println("Selamat! Kamu berhasil keluar dari labirin dengan skor akhir: " + skor);
        } else {
            System.out.println("Energi kamu habis di Ruangan " + ruangan + ". Skor akhir: " + skor);
        }

        scanner.close();
    }

    private static String beriPetunjukGema(int aman, int jebakan, Random random) {
        String[] namaJalur = {"KIRI", "TENGAH", "KANAN"};
        int jenisPetunjuk = random.nextInt(2);

        if (jenisPetunjuk == 0) {
            return "Terdengar suara tetesan air yang tenang dari arah " + namaJalur[aman] + ".";
        } else {
            return "Angin dingin yang mencurigakan berembus dari sisi " + namaJalur[jebakan] + ".";
        }
    }
}
