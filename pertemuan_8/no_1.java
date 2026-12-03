package pertemuan_8;

import java.util.Scanner;

public class no_1 {
    public static int hitungFaktorial(int n) {
        int hasil = 1;

        for (int i = 1; i <= n; i++) {
            hasil = hasil * i;
        }

        return hasil;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan: ");
        int n = input.nextInt();

        System.out.println("Nilai faktorial = " + hitungFaktorial(n));
    }
}

