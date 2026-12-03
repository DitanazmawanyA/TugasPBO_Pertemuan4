package pertemuan_6;

import java.util.Scanner;
import java.util.Arrays;

public class no_3 {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen: ");
        int n = input.nextInt();

        int[] angka = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Angka ke-" + i + ": ");
            angka[i] = input.nextInt();
        }

        int terbesar = angka[0];
        int terkecil = angka[0];
        int indeksBesar = 0;
        int indeksKecil = 0;
        int jumlah = 0;

        for (int i = 0; i < n; i++) {
            jumlah = jumlah + angka[i];

            if (angka[i] > terbesar) {
                terbesar = angka[i];
                indeksBesar = i;
            }

            if (angka[i] < terkecil) {
                terkecil = angka[i];
                indeksKecil = i;
            }
        }

        System.out.println("Nilai terbesar: " + terbesar);
        System.out.println("Indeks terbesar: " + indeksBesar);

        System.out.println("Nilai terkecil: " + terkecil);
        System.out.println("Indeks terkecil: " + indeksKecil);

        System.out.println("Jumlah: " + jumlah);
        System.out.println("Rata-rata: " + (double) jumlah / n);

        System.out.print("Masukkan NPM: ");
        int npm = input.nextInt();

        int total = 0;

        if (npm % 2 == 0) {
            for (int i = 1; i < n; i += 2) {
                total = total + angka[i];
            }
            System.out.println("Jumlah indeks ganjil: " + total);
        } else {
            for (int i = 0; i < n; i += 2) {
                total = total + angka[i];
            }
            System.out.println("Jumlah indeks genap: " + total);
        }

        if (total % 2 == 0) {
            System.out.println("Hasilnya Genap");
        } else {
            System.out.println("Hasilnya Ganjil");
        }

        Arrays.sort(angka);

        System.out.println("Array setelah diurutkan:");

        for (int i = 0; i < n; i++) {
            System.out.println(angka[i]);
        }
    }
}
