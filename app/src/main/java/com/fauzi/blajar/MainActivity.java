package com.fauzi.blajar;

import java.util.Scanner;
import java.util.Random;
import javax.sound.sampled.*;

public class GameTunanetra {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random acak = new Random();

        int playerX = 5, playerY = 5;
        int hantuX = 0, hantuY = 0;
        int kunciX = 8, kunciY = 8;
        int bonekaX = 5, bonekaY = 9;
        int kunciDapat = 0;

        System.out.println("=== GAME HOROR UNTUK TUNANETRA ===");
        System.out.println("Ketik W A S D lalu ENTER untuk jalan.");
        System.out.println("Cari 3 kunci. Kalau ketemu boneka, ketik MUSNAH.");
        System.out.println("TING = Kunci dekat. DUNG = Hantu dekat.");
        System.out.println("Game dimulai!");

        while (true) {
            System.out.print("Jalan kemana? W/A/S/D atau MUSNAH : ");
            String jalan = input.nextLine().trim().toUpperCase();

            if (jalan.equals("")) {
                System.out.println("Belum ketik apa-apa. Coba lagi!");
                continue;
            }

            // === SUDAH DIBETULIN 1: MUSNAH CUKUP 1X ===
            if (jalan.equals("MUSNAH")) {
                int jarakBonekaCek = Math.abs(bonekaX - playerX) + Math.abs(bonekaY - playerY);
                if (jarakBonekaCek == 0 && kunciDapat >= 3) {
                    System.out.println("BERHASIL! Boneka berhantu sudah dimusnahkan! KAMU MENANG!");
                    bunyi(1000, 300);
                    bunyi(800, 300);
                    bunyi(1200, 500);
                    break;
                } else if (jarakBonekaCek == 0) {
                    System.out.println("Belum bisa! Kamu baru dapat " + kunciDapat + " kunci. Butuh 3!");
                    continue;
                } else {
                    System.out.println("Bonekanya belum ketemu! Cari dulu!");
                    continue;
                }
            }

            // === SUDAH DIBETULIN 2: ADA BATAS PETA 0 SAMPAI 9 ===
            if (jalan.equals("W")) {
                if (playerY > 0) playerY--;
                else System.out.println("Mentok! Sudah di ujung atas!");
            } else if (jalan.equals("S")) {
                if (playerY < 9) playerY++;
                else System.out.println("Mentok! Sudah di ujung bawah!");
            } else if (jalan.equals("A")) {
                if (playerX > 0) playerX--;
                else System.out.println("Mentok! Sudah di ujung kiri!");
            } else if (jalan.equals("D")) {
                if (playerX < 9) playerX++;
                else System.out.println("Mentok! Sudah di ujung kanan!");
            } else {
                // === SUDAH DIBETULIN 3: SALAH KETIK, HANTU DIEM ===
                System.out.println("Perintah salah! Cuma W A S D atau MUSNAH ya!");
                continue;
            }

            // Hantu jalan 1 langkah
            if (hantuX < playerX) hantuX++;
            if (hantuX > playerX) hantuX--;
            if (hantuY < playerY) hantuY++;
            if (hantuY > playerY) hantuY--;

            int jarakHantu = Math.abs(hantuX - playerX) + Math.abs(hantuY - playerY);
            int jarakKunci = Math.abs(kunciX - playerX) + Math.abs(kunciY - playerY);
            int jarakBoneka = Math.abs(bonekaX - playerX) + Math.abs(bonekaY - playerY);

            if (jarakHantu <= 1) {
                System.out.println("BOOO! KAMU KETANGKEP HANTU! GAME OVER!");
                bunyi(100, 700);
                bunyi(100, 700);
                break;
            }

            if (jarakKunci == 0) {
                kunciDapat++;
                System.out.println("YEAY! Dapat kunci ke " + kunciDapat + ". Sisa " + (3 - kunciDapat) + " lagi!");
                bunyi(1200, 400);
                do {
                    kunciX = acak.nextInt(10);
                    kunciY = acak.nextInt(10);
                } while (kunciX == playerX && kunciY == playerY);
            }

            if (jarakBoneka == 0) {
                System.out.println("KAMU KETEMU BONEKA BERHANTU!");
                if (kunciDapat >= 3) {
                    System.out.println("Kamu punya 3 kunci! Ketik MUSNAH sekarang!");
                } else {
                    System.out.println("Kamu baru dapat " + kunciDapat + " kunci. Cari lagi!");
                }
            }

            if (jarakHantu <= 3) {
                System.out.println("Awas! Hantu dekat! Lari!");
                bunyi(150, 200);
                bunyi(150, 200);
            } else if (jarakKunci <= 2) {
                System.out.println("Kunci dekat! Terus jalan!");
                bunyi(900, 200);
            } else if (jarakBoneka <= 2) {
                System.out.println("Boneka dekat!");
                bunyi(600, 200);
            } else {
                System.out.println("Aman. Kamu punya " + kunciDapat + " kunci. Lanjut!");
                bunyi(400, 100);
            }
        }
        System.out.println("Terima kasih sudah bermain!");
        input.close();
    }

    static void bunyi(int frekuensi, int lama) {
        try {
            int sampleRate = 8000;
            byte[] data = new byte[sampleRate * lama / 1000];
            for (int i = 0; i < data.length; i++) {
                data[i] = (byte) (Math.sin(2 * Math.PI * frekuensi * i / sampleRate) * 100);
            }
            AudioFormat format = new AudioFormat(sampleRate, 8, 1, true, false);
            SourceDataLine line = AudioSystem.getSourceDataLine(format);
            line.open(format);
            line.start();
            line.write(data, 0, data.length);
            line.drain();
            line.close();
        } catch (Exception e) {
            System.out.print("\u0007");
        }
    }
}