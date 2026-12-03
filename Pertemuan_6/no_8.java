package pertemuan_6;

import java.util.Scanner;

class AnakThread extends Thread {

    int nomor;

    AnakThread(int nomor) {
        this.nomor = nomor;
    }

    public void run() {
        System.out.println("Thread ke-" + nomor + " berjalan");
    }
}

public class no_8 {
      public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah thread: ");
        int jumlah = input.nextInt();

        for (int i = 1; i <= jumlah; i++) {
            AnakThread thread = new AnakThread(i);
            thread.start();
        }
    }
}
