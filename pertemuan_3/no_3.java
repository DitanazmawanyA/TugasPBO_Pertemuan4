package pertemuan_3;

import java.util.Scanner;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class no_3 {
    public static void main(String[] args) throws IOException {

        // MENGGUNAKAN SCANNER
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== MENGGUNAKAN SCANNER ===");

        System.out.print("Masukkan nama : ");
        String namaScanner = scanner.nextLine();

        System.out.print("Masukkan umur : ");
        int umurScanner = scanner.nextInt();

        System.out.println("Nama : " + namaScanner);
        System.out.println("Umur : " + umurScanner);

        // MENGGUNAKAN BUFFEREDREADER
        BufferedReader reader =
                new BufferedReader(new InputStreamReader(System.in));

        System.out.println("\n=== MENGGUNAKAN BUFFEREDREADER ===");

        System.out.print("Masukkan nama : ");
        String namaReader = reader.readLine();

        System.out.print("Masukkan umur : ");
        int umurReader = Integer.parseInt(reader.readLine());

        System.out.println("Nama : " + namaReader);
        System.out.println("Umur : " + umurReader);
    }
}
