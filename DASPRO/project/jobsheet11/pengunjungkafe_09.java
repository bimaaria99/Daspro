public class pengunjungkafe_09 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Pengunjung Kafe:");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung("Bima");
        daftarPengunjung("Fahmi", "Galih", "Rizki", "Rizal");
        daftarPengunjung(5, "Bima", "Ayu");

        System.out.println(hitungTotalBelanja(15000));
        System.out.println(hitungTotalBelanja(15000, 20000, 22000));
        System.out.println(hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    }
}
