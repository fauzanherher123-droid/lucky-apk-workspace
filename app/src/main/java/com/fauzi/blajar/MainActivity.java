package com.fauzi.blajar;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class GameMemancing {

    static class Ikan {
        String nama;
        int nilaiPoin;
        int kesulitan; // Persentase peluang lepas (0 - 100)
        int bobotMuncul; // Semakin besar, semakin sering muncul

        Ikan(String nama, int nilaiPoin, int kesulitan, int bobotMuncul) {
            this.nama = nama;
            this.nilaiPoin = nilaiPoin;
            this.kesulitan = kesulitan;
            this.bobotMuncul = bobotMuncul;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        Ikan[] daftarIkan = {
            new Ikan("Sepatu Bot Bekas", 0, 5, 20),
            new Ikan("Ikan Teri", 10, 15, 30),
            new Ikan("Ikan Nila", 25, 25, 22),
            new Ikan("Ikan Lele", 35, 30, 15),
            new Ikan("Ikan Kakap", 60, 45, 8),
            new Ikan("Ikan Tuna", 100, 60, 5)
        };

        int totalBobot = 0;
        for (Ikan ikan : daftarIkan) {
            totalBobot += ikan.bobotMuncul;
        }

        List<String> inventaris = new ArrayList<>();
        int totalSkor = 0;

        System.out.println("=== SELAMAT DATANG DI GAME MEMANCING ===");
        System.out.println("Ketik [1] lempar kail | [2] lihat tangkapan | [0] keluar");

        while (true) {
            System.out.print("\nPilihanmu: ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String pilihan = scanner.nextLine().trim();

            if (pilihan.equals("0")) {
                System.out.println("\nTerima kasih sudah bermain! Total skor akhirmu: " + totalSkor);
                break;
            } else if (pilihan.equals("2")) {
                tampilkanInventaris(inventaris, totalSkor);
            } else if (pilihan.equals("1")) {
                System.out.print("Melempar kail");
                int jumlahTitik = random.nextInt(3) + 2; // 2 sampai 4 titik

                try {
                    for (int i = 0; i < jumlahTitik; i++) {
                        Thread.sleep(700);
                        System.out.print(".");
                    }
                    System.out.println();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                if (random.nextInt(100) < 80) {
                    Ikan target = pilihIkanBerdasarkanBobot(daftarIkan, totalBobot, random);
                    System.out.println("Sesuatu menggigit kailmu! Tekan [ENTER] untuk menarik!");
                    if (scanner.hasNextLine()) {
                        scanner.nextLine();
                    }

                    if (random.nextInt(100) < target.kesulitan) {
                        System.out.println("Yah, " + target.nama + " lepas saat ditarik!");
                    } else {
                        System.out.println("Berhasil mendapat " + target.nama + " (+" + target.nilaiPoin + " poin)");
                        inventaris.add(target.nama);
                        totalSkor += target.nilaiPoin;
                    }
                } else {
                    System.out.println("Belum ada yang menyambar umpan.");
                }
            } else {
                System.out.println("Pilihan tidak valid. Masukkan 1, 2, atau 0.");
            }
        }

        scanner.close();
    }

    private static Ikan pilihIkanBerdasarkanBobot(Ikan[] daftarIkan, int totalBobot, Random random) {
        int acak = random.nextInt(totalBobot);
        int kumulatif = 0;
        for (Ikan ikan : daftarIkan) {
            kumulatif += ikan.bobotMuncul;
            if (acak < kumulatif) {
                return ikan;
            }
        }
        return daftarIkan[0];
    }

    private static void tampilkanInventaris(List<String> inventaris, int totalSkor) {
        System.out.println("\n--- TAS TANGKAPAN ---");
        System.out.println("Total Skor: " + totalSkor);
        if (inventaris.isEmpty()) {
            System.out.println("Belum ada tangkapan.");
        } else {
            for (int i = 0; i < inventaris.size(); i++) {
                System.out.println((i + 1) + ". " + inventaris.get(i));
            }
        }
    }
}