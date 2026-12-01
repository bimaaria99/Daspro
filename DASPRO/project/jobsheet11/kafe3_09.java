import java.util.Scanner;

public class kafe3_09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        menu("Bima", true);

        int totalBayar = 0;
        System.out.print("Berapa jenis menu? ");
        int jenis = sc.nextInt();

        for (int i = 1; i <= jenis; i++) {
            System.out.print("Nomor menu ke-" + i + ": ");
            int pilihan = sc.nextInt();

            if (pilihan < 1 || pilihan > 6) {
                System.out.println("Menu tidak tersedia");
                i--;
                continue;
            }

            System.out.print("Jumlah item: ");
            int banyakItem = sc.nextInt();
            totalBayar += hitungTotalHarga(pilihan, banyakItem);
        }

        sc.nextLine();
        System.out.print("Kode promo: ");
        String kodePromo = sc.nextLine();

        int diskon = hitungDiskon(totalBayar, kodePromo, true);
        int totalBayarSetelahDiskon = totalBayar - diskon;

        System.out.println("Diskon: Rp " + diskon);
        System.out.println("Total harga yang harus dibayar: Rp " + totalBayarSetelahDiskon);
        sc.close();
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persen = 0;

        if (kodePromo.equals("DISKON50")) {
            persen = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persen = 30;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persen += 10;
        }

        return total * persen / 100;
    }

    public static int hitungTotalHarga(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        return hargaItems[pilihanMenu - 1] * banyakItem;
    }

    public static void menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah anggota member. Dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("====== MENU KAFE ======");
        System.out.println("1. Kopi Hitam Rp 15.000");
        System.out.println("2. Cappuccino Rp 20.000");
        System.out.println("3. Latte Rp 22.000");
        System.out.println("4. Teh Tarik Rp 12.000");
        System.out.println("5. Roti Bakar Rp 10.000");
        System.out.println("6. Mie Goreng Rp 18.000");
        System.out.println("=======================");
    }
}