package pertemuan_8;

import java.util.Scanner;

public class no_4 {

    double harga;
    int jumlah;
    double diskon;

    public no_4(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    public no_4(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    public no_4(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    public double hitungTotal() {
        double total = harga * jumlah;
        double potongan = total * diskon / 100;

        return total - potongan;
    }

    public void tampilkan() {
        System.out.println("Harga Barang : " + harga);
        System.out.println("Jumlah Barang: " + jumlah);
        System.out.println("Diskon       : " + diskon + "%");
        System.out.println("Total Harga  : " + hitungTotal());
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan harga barang: ");
        double harga = input.nextDouble();

        System.out.print("Masukkan jumlah barang: ");
        int jumlah = input.nextInt();

        System.out.print("Masukkan diskon (%): ");
        double diskon = input.nextDouble();

        no_4 kasir = new no_4(harga, jumlah, diskon);

        System.out.println("\n=== DATA KASIR ===");
        kasir.tampilkan();
    }
}
