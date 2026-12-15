package com.fauzi.blajar;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.Scanner;

public class GameBerburuHarta {
    private static final int UKURAN = 8;
    private static final char KABUT = '?';
    private static final char KOSONG = '.';
    private static final char TERBUKA = '*';
    private static final char RINTANGAN = 'X';
    private static final char KUNCI = 'K';
    private static final char HARTA = 'H';
    private static final char PEMAIN = 'P';

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        char[][] petaAsli = new char[UKURAN][UKURAN];
        boolean[][] terlihat = new boolean[UKURAN][UKURAN];

        for (int i = 0; i < UKURAN; i++) {
            for (int j = 0; j < UKURAN; j++) {
                petaAsli[i][j] = KOSONG;
            }
        }

        int pemainX = 0;
        int pemainY = 0;
        bukaAreaSekitar(terlihat, pemainX, pemainY);

        // Tempatkan rintangan secara acak dan pastikan jalur tetap terbuka
        int jumlahRintangan = 7;
        for (int i = 0; i < jumlahRintangan; i++) {
            int rx = random.nextInt(UKURAN);
            int ry = random.nextInt(UKURAN);
            if ((rx == pemainX && ry == pemainY) || petaAsli[rx][ry] != KOSONG) {
                i--;
                continue;
            }
            petaAsli[rx][ry] = RINTANGAN;
            if (!semuaKosongTerjangkau(petaAsli, pemainX, pemainY)) {
                petaAsli[rx][ry] = KOSONG;
                i--;
            }
        }

        // Tempatkan kunci dengan jarak minimal 3 langkah dan jalur valid
        int kunciX, kunciY;
        do {
            kunciX = random.nextInt(UKURAN);
            kunciY = random.nextInt(UKURAN);
        } while (petaAsli[kunciX][kunciY] != KOSONG
                || jarakManhattan(pemainX, pemainY, kunciX, kunciY) < 3
                || !bisaDijangkau(petaAsli, pemainX, pemainY, kunciX, kunciY));
        petaAsli[kunciX][kunciY] = KUNCI;

        // Tempatkan harta karun jauh dari pemain dan bisa dijangkau
        int hartaX, hartaY;
        do {
            hartaX = random.nextInt(UKURAN);
            hartaY = random.nextInt(UKURAN);
        } while (petaAsli[hartaX][hartaY] != KOSONG
                || jarakManhattan(pemainX, pemainY, hartaX, hartaY) < 5
                || !bisaDijangkau(petaAsli, pemainX, pemainY, hartaX, hartaY));
        petaAsli[hartaX][hartaY] = HARTA;

        int langkah = 0;
        boolean punyaKunci = false;
        boolean menang = false;

        System.out.println("=== GAME BERBURU HARTA KARUN (v3) ===");
        System.out.println("Ambil Kunci (K) dulu, lalu temukan Harta Karun (H)! Hindari Rintangan (X).");
        System.out.println("Kontrol: W (Atas), S (Bawah), A (Kiri), D (Kanan)");

        while (!menang) {
            cetakPeta(petaAsli, terlihat, pemainX, pemainY, menang);

            int targetX = punyaKunci ? hartaX : kunciX;
            int targetY = punyaKunci ? hartaY : kunciY;
            String namaTarget = punyaKunci ? "Harta Karun" : "Kunci";
            int jarak = jarakManhattan(pemainX, pemainY, targetX, targetY);

            System.out.println("Langkah: " + langkah
                    + " | Kunci: " + (punyaKunci ? "Sudah didapat" : "Belum ada")
                    + " | Radar " + namaTarget + ": " + statusRadar(jarak));
            System.out.print("Arah (W/A/S/D): ");

            String input = scanner.nextLine().trim().toUpperCase();
            if (input.isEmpty()) {
                continue;
            }

            int nextX = pemainX;
            int nextY = pemainY;

            switch (input.charAt(0)) {
                case 'W': nextX--; break;
                case 'S': nextX++; break;
                case 'A': nextY--; break;
                case 'D': nextY++; break;
                default:
                    System.out.println("Input tidak valid! Gunakan W, A, S, atau D.");
                    continue;
            }

            if (nextX < 0 || nextX >= UKURAN || nextY < 0 || nextY >= UKURAN) {
                System.out.println("Mentok batas peta! Coba arah lain.");
                continue;
            }

            if (petaAsli[nextX][nextY] == RINTANGAN) {
                terlihat[nextX][nextY] = true;
                System.out.println("Ada rintangan (X) di depan! Jalannya terhalang.");
                continue;
            }

            if (petaAsli[pemainX][pemainY] == KOSONG) {
                petaAsli[pemainX][pemainY] = TERBUKA;
            }

            pemainX = nextX;
            pemainY = nextY;
            langkah++;
            bukaAreaSekitar(terlihat, pemainX, pemainY);

            if (pemainX == kunciX && pemainY == kunciY && !punyaKunci) {
                punyaKunci = true;
                petaAsli[kunciX][kunciY] = TERBUKA;
                System.out.println("Kunci berhasil diambil! Sekarang radar mengarah ke Harta Karun.");
            } else if (pemainX == hartaX && pemainY == hartaY) {
                if (punyaKunci) {
                    menang = true;
                    cetakPeta(petaAsli, terlihat, pemainX, pemainY, menang);
                    System.out.println("Selamat! Harta karun berhasil dibuka dalam " + langkah + " langkah!");
                } else {
                    System.out.println("Harta karun ditemukan, tapi pintunya terkunci! Cari Kunci (K) terlebih dahulu.");
                }
            }
        }

        scanner.close();
    }

    private static boolean semuaKosongTerjangkau(char[][] peta, int startX, int startY) {
        boolean[][] dikunjungi = new boolean[UKURAN][UKURAN];
        Queue<int[]> antrean = new LinkedList<>();
        antrean.add(new int[]{startX, startY});
        dikunjungi[startX][startY] = true;

        int[][] arah = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        while (!antrean.isEmpty()) {
            int[] curr = antrean.poll();
            for (int[] d : arah) {
                int nx = curr[0] + d[0];
                int ny = curr[1] + d[1];
                if (nx >= 0 && nx < UKURAN && ny >= 0 && ny < UKURAN
                        && !dikunjungi[nx][ny] && peta[nx][ny] != RINTANGAN) {
                    dikunjungi[nx][ny] = true;
                    antrean.add(new int[]{nx, ny});
                }
            }
        }

        for (int i = 0; i < UKURAN; i++) {
            for (int j = 0; j < UKURAN; j++) {
                if (peta[i][j] != RINTANGAN && !dikunjungi[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean bisaDijangkau(char[][] peta, int startX, int startY, int targetX, int targetY) {
        boolean[][] dikunjungi = new boolean[UKURAN][UKURAN];
        Queue<int[]> antrean = new LinkedList<>();
        antrean.add(new int[]{startX, startY});
        dikunjungi[startX][startY] = true;

        int[][] arah = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        while (!antrean.isEmpty()) {
            int[] curr = antrean.poll();
            if (curr[0] == targetX && curr[1] == targetY) {
                return true;
            }
            for (int[] d : arah) {
                int nx = curr[0] + d[0];
                int ny = curr[1] + d[1];
                if (nx >= 0 && nx < UKURAN && ny >= 0 && ny < UKURAN
                        && !dikunjungi[nx][ny] && peta[nx][ny] != RINTANGAN) {
                    dikunjungi[nx][ny] = true;
                    antrean.add(new int[]{nx, ny});
                }
            }
        }
        return false;
    }

    private static void bukaAreaSekitar(boolean[][] terlihat, int x, int y) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                int nx = x + dx;
                int ny = y + dy;
                if (nx >= 0 && nx < UKURAN && ny >= 0 && ny < UKURAN) {
                    terlihat[nx][ny] = true;
                }
            }
        }
    }

    private static int jarakManhattan(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    private static void cetakPeta(char[][] petaAsli, boolean[][] terlihat, int pemainX, int pemainY, boolean menang) {
        System.out.println();
        for (int i = 0; i < UKURAN; i++) {
            for (int j = 0; j < UKURAN; j++) {
                if (i == pemainX && j == pemainY) {
                    System.out.print((menang ? HARTA : PEMAIN) + " ");
                } else if (!terlihat[i][j]) {
                    System.out.print(KABUT + " ");
                } else {
                    System.out.print(petaAsli[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    private static String statusRadar(int jarak) {
        if (jarak == 0) {
            return "Tepat di lokasi!";
        } else if (jarak == 1) {
            return "Sangat Panas (1 langkah lagi!)";
        } else if (jarak <= 2) {
            return "Panas";
        } else if (jarak <= 4) {
            return "Hangat";
        } else if (jarak <= 6) {
            return "Dingin";
        } else {
            return "Sangat Dingin";
        }
    }
}