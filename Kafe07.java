import java.util.Scanner;

public class Kafe07 {

    public static int hitungTotalHarga07(int pilihanMenu, int banyakItem){
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung, int total) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("\nAnda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("\n1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3.   Latte    - Rp 22,000");
        System.out.println("4. Teh Tarik  - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("\n=========================");
        System.out.println("Silahkan pilih menu yang Anda inginkan");

        System.out.println("\nTotal harga yang kamu pesan sebesar: Rp "+ total);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nMasukkan nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("\nApakah Anda member? (y/n): ");
        char status = sc.next().charAt(0);
        System.out.print("\nMasukkan jam kunjung (0-23): ");
        int jam = sc.nextInt();
        System.err.print("\nMasukkan nomor menu yang ingin anda pesan: ");
        int menu = sc.nextInt();
        System.out.print("\nMasukkan jumlah menu yang ingin anda pesan: ");
        int jumlah = sc.nextInt();

        boolean member = (status == 'y' || status == 'Y');

        int total = hitungTotalHarga07(menu, jumlah);
        Menu(nama, member, jam, total);

        sc.close();
    }
}