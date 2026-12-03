import java.util.Scanner;

public class nilaimhs_09 {
    public static double inputNilai(Scanner sc, String label) {
        System.out.print("Nilai " + label + ": ");
        double nilai = sc.nextDouble();

        while (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid, harus 0-100. Ulangi!");
            System.out.print("Nilai " + label + ": ");
            nilai = sc.nextDouble();
        }
        return nilai;
    }
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }
    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lagi;

        do {
            System.out.println();
            System.out.print("Nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilai(sc, "Kuis");
            double uts = inputNilai(sc, "UTS");
            double uas = inputNilai(sc, "UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilai(sc, "Tugas " + i);
            }
            double rataTugas = totalTugas / 5;
            sc.nextLine(); 

            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            System.out.println("Nilai Akhir : " + nilaiAkhir);
            System.out.println("Status      : " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.nextLine();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println();
        System.out.println("=== REKAP KELAS ===");
        System.out.println("Jumlah mahasiswa : " + jumlahMhs);
        System.out.println("Jumlah lulus     : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}