package pertemuan_8;

import java.util.Scanner;

public class no_2 {

    public static int pangkat(int angka, int pangkat) {
        int hasil = 1;

        for (int i = 1; i <= pangkat; i++) {
            hasil = hasil * angka;
        }

        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        System.out.print("Masukkan pangkat: ");
        int p = input.nextInt();

        System.out.println("Hasil = " + pangkat(angka, p));
    }
}