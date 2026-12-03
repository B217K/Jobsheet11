public class PengunjungCafe07 {
    public static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int i = 0; i < harga.length; i++) {
            total += harga[i];
        }

        return total;
    }
    public static void main(String[] args) {

        int total1 = hitungTotalBelanja(15000);
        int total3 = hitungTotalBelanja(15000, 20000, 10000);
        int total5 = hitungTotalBelanja(15000, 20000, 10000, 12000, 18000);

        System.out.println("Total 1 barang: Rp " + total1);
        System.out.println("Total 3 barang: Rp " + total3);
        System.out.println("Total 5 barang: Rp " + total5);
    }
}