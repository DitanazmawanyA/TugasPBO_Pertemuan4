package pertemuan_3;

import java.util.Scanner;

public class no_7 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int jumlahNovel, lembarPerNovel;
        int totalLembar, totalDetik;
        int hari, jam, menit, detik;

        System.out.print("Banyaknya novel : ");
        jumlahNovel = input.nextInt();

        System.out.print("Tebal lembar per novel : ");
        lembarPerNovel = input.nextInt();

        totalLembar = jumlahNovel * lembarPerNovel;

        // 1 lembar = 1 detik
        totalDetik = totalLembar;

        hari = totalDetik / 86400;
        totalDetik = totalDetik % 86400;

        jam = totalDetik / 3600;
        totalDetik = totalDetik % 3600;

        menit = totalDetik / 60;
        detik = totalDetik % 60;

        System.out.println("\n===== WAKTU PERCETAKAN =====");
        System.out.println("Total lembar : " + totalLembar);
        System.out.println("Waktu yang diperlukan : "
                + hari + " hari "
                + jam + " jam "
                + menit + " menit "
                + detik + " detik");
    }
}