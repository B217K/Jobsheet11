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

        L = p*l;
        System.out.println("Luas persegi panjang adalah: "+ L);
        vol = L*t:
        System.out.println("Volume baloknya: "+ vol);
        
        sc.close();
    }
}
