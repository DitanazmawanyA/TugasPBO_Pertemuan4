package pertemuan_6;

import java.util.Scanner;

public class no_6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Jumlah bilangan: ");
            int n = Integer.parseInt(input.nextLine());

            int[] angka = new int[n];
            int jumlah = 0;

            for (int i = 0; i < n; i++) {
                System.out.print("Masukkan angka ke-" + (i + 1) + ": ");
                angka[i] = Integer.parseInt(input.nextLine());

                jumlah = jumlah + angka[i];
            }

            double rata = (double) jumlah / n;

            System.out.println("Jumlah: " + jumlah);
            System.out.println("Rata-rata: " + rata);

        } catch (NumberFormatException e) {
            System.out.println("Kesalahan! Input harus berupa angka.");
        } catch (NegativeArraySizeException e) {
            System.out.println("Jumlah bilangan tidak boleh negatif.");
        }
    }
}
