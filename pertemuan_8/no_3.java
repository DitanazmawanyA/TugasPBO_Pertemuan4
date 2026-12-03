package pertemuan_8;

import java.util.Scanner;

public class no_3 {

    public static String ubahBiner(int angka) {
        String hasil = "";

        while (angka > 0) {
            int sisa = angka % 2;
            hasil = sisa + hasil;
            angka = angka / 2;
        }

        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan: ");
        int angka = input.nextInt();

        System.out.println("Bilangan biner = " + ubahBiner(angka));
    }
}
