import java.util.Scanner;

public class hitungbalok_09 {
    static int hitungLuas(int panjang, int lebar) {
        return panjang * lebar;
    }

    static int hitungVolume(int tinggi, int panjang, int lebar) {
        return hitungLuas(panjang, lebar) * tinggi;
    }
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
    return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p, l, t, luas, volume, luasPermukaan ;

        System.out.print("Masukkan Panjang : ");
        p = sc.nextInt();
        System.out.print("Masukkan Lebar : ");
        l = sc.nextInt();
        System.out.print("Masukkan Tinggi : ");
        t = sc.nextInt();

        luas = hitungLuas(p, l);
        volume = hitungVolume(t, p, l);

        System.out.println("Luas persegi panjang adalah " + luas);
        System.out.println("Volume balok adalah " + volume);

        sc.close();
    }
}
