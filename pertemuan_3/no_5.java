package pertemuan_3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class no_5 {
    public static void main(String[] args) throws IOException {

        BufferedReader input =
                new BufferedReader(new InputStreamReader(System.in));

        int mangga, jambu, tetangga, jambuPerTetangga, manggaBusuk;
        int totalJambu, manggaBaik, totalBuah;

        System.out.print("Jumlah mangga yang dibeli : ");
        mangga = Integer.parseInt(input.readLine());

        System.out.print("Jumlah tetangga : ");
        tetangga = Integer.parseInt(input.readLine());

        System.out.print("Jambu untuk setiap tetangga : ");
        jambuPerTetangga = Integer.parseInt(input.readLine());

        System.out.print("Jumlah mangga busuk : ");
        manggaBusuk = Integer.parseInt(input.readLine());

        totalJambu = tetangga * jambuPerTetangga;
        manggaBaik = mangga - manggaBusuk;
        totalBuah = manggaBaik + totalJambu;

        System.out.println("\n===== HASIL =====");
        System.out.println("Mangga yang baik : " + manggaBaik);
        System.out.println("Total jambu      : " + totalJambu);
        System.out.println("Total buah dibeli: " + totalBuah);
    }
}
