import java.util.Scanner;

public class rekaplaundry03_09 {
    static Scanner sc = new Scanner(System.in);
    static String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] harga = {6000, 8000, 5000, 12000};
    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
    static int[][] data = new int[4][6];

    static void inputData() {
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 6; j++) {
                System.out.print(layanan[i] + " - " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
    }

    static void tampilData() {
        System.out.printf("%-14s%-10s", "Layanan", "Harga/kg");
        for (String h : hari) System.out.printf("%-8s", h);
        System.out.println();
        for (int i = 0; i < 4; i++) {
            System.out.printf("%-14s%-10d", layanan[i], harga[i]);
            for (int b : data[i]) System.out.printf("%-8d", b);
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int b : data[idxLayanan]) total += b;
        return total;
    }

    static void layananTertinggi() {
        int max = 0;
        for (int i = 1; i < 4; i++)
            if (totalPerLayanan(data, i) > totalPerLayanan(data, max)) max = i;
        System.out.println("Layanan tertinggi: " + layanan[max] + " (" + totalPerLayanan(data, max) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idx = 0, maks = 0;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int[] baris : data) total += baris[j];
            if (total > maks) { maks = total; idx = j; }
        }
        return idx;
    }

    static void hitungPendapatan() {
        int semua = 0;
        for (int i = 0; i < 4; i++) {
            int p = totalPerLayanan(data, i) * harga[i];
            semua += p;
            System.out.println(layanan[i] + ": Rp" + p);
        }
        System.out.println("Total pendapatan: Rp" + semua);
    }

    public static void main(String[] args) {
        inputData();
        tampilData();
        layananTertinggi();
        System.out.println("Hari tersibuk: " + hari[hariTersibuk(data)]);
        hitungPendapatan();
    }
}