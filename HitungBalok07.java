import java.util.Scanner;

public class HitungBalok07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("MAsukkan Panjang: ");
        p = sc.nextInt();
        System.out.print("MAsukkan Lebar: ");
        l = sc.nextInt();
        System.out.print("Masukkan tinggi: ");
        t = sc.nextInt();

        L = hitungLuas(p,l);
        System.out.println("Luas persegi panjang: "+ L);
        
        vol = hitungVolume(p,l,t);
        System.out.println("Volume balok: "+ vol);

        sc.close();
    }
    public static int hitungLuas(int pj, int lb) {
        int Luas = pj*lb;
        return Luas;
    }
    public static int hitungVolume(int a, int b, int tg) {
        int Volume = hitungLuas(a,b)*tg;
        return Volume;

    }
}
