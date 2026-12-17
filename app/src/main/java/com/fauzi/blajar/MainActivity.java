package com.fauzi.blajar;

import java.util.Scanner;

public class GameMemasak {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] resepNama = {"Nasi Goreng", "Telur Dadar", "Mie Rebus"};
        String[][] resepBahan = {
            {"nasi", "telur", "kecap"},
            {"telur", "garam", "minyak"},
            {"mie", "air", "bumbu"}
        };

        int skor = 0;
        boolean mainLagi = true;

        System.out.println("=== SELAMAT DATANG DI DAPUR MINI ===");

        while (mainLagi) {
            int indexResep = (int) (Math.random() * resepNama.length);
            String targetMasakan = resepNama[indexResep];
            String[] bahanDibutuhkan = resepBahan[indexResep];

            System.out.println("\nPesanan masuk: " + targetMasakan);
            System.out.println("Bahan yang harus kamu masukkan satu per satu:");
            for (String b : bahanDibutuhkan) {
                System.out.println("- " + b);
            }

            boolean berhasil = true;
            for (int i = 0; i < bahanDibutuhkan.length; i++) {
                System.out.print("Masukkan bahan ke-" + (i + 1) + ": ");
                String pilihan = input.nextLine().trim().toLowerCase();

                if (!pilihan.equals(bahanDibutuhkan[i])) {
                    System.out.println("Ups! Salah memasukkan bahan (seharusnya '" + bahanDibutuhkan[i] + "'). Masakan gagal!");
                    berhasil = false;
                    break;
                }
            }

            if (berhasil) {
                skor += 100;
                System.out.println("Mantap! " + targetMasakan + " berhasil dimasak! +100 poin.");
            }

            System.out.println("Skor kamu saat ini: " + skor);
            System.out.print("Mau masak pesanan berikutnya? (ya/tidak): ");
            String lanjut = input.nextLine().trim().toLowerCase();

            if (!lanjut.equals("ya")) {
                mainLagi = false;
            }
        }

        System.out.println("\nPermainan selesai! Total skor akhir kamu: " + skor);
        input.close();
    }
}
