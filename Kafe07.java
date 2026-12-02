
import java.util.Scanner;

public class Kafe07 {

    public static int hitungTotalHarga07(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung, int total) {

        System.out.println("\nSelamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("\nAnda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }
        System.out.println("Total harga pesanan: Rp " + total);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Apakah Anda member? (y/n): ");
        char status = sc.next().charAt(0);
        System.out.print("Masukkan jam kunjung (0-23): ");
        int jam = sc.nextInt();

        int total = 0;
        char ulang;
        do {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("\n1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3.   Latte    - Rp 22,000");
        System.out.println("4. Teh Tarik  - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("\n=========================");
        System.out.println("Silahkan pilih menu yang Anda inginkan");

        System.out.print("\n\nMasukkan nomor menu yang ingin anda pesan: ");
            int menu = sc.nextInt();

            if (menu < 1 || menu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah pesanan: ");
                int jumlah = sc.nextInt();
                int subtotal = hitungTotalHarga07(menu, jumlah);
                total += subtotal;
                System.out.println("Subtotal pesanan: Rp " + subtotal);
            }
            System.out.print("\nApakah ingin memesan lagi? (y/n): ");
            ulang = sc.next().charAt(0);
        } 
        while (ulang == 'y' || ulang == 'Y');

        boolean member = (status == 'y' || status == 'Y');
        Menu(nama, member, jam, total);

        sc.close();
    }
}
