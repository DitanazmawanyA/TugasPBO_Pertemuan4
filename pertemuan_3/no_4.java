package pertemuan_3;

import java.util.Scanner;

public class no_4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double massa, kecepatan, jariJari, gaya;

        System.out.print("Masukkan massa (kg)       : ");
        massa = input.nextDouble();

        System.out.print("Masukkan kecepatan (m/s) : ");
        kecepatan = input.nextDouble();

        System.out.print("Masukkan jari-jari (m)    : ");
        jariJari = input.nextDouble();

        gaya = (massa * kecepatan * kecepatan) / jariJari;

        System.out.println("\nGaya Sentripetal = " + gaya + " N");
    }
}
