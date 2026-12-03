package pertemuan_8;

public class no_7 {

    public static void tampilkanAngka(int[] angka) {
        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i] + " ");
        }
    }

    public static void main(String[] args) {

        int[] angka = {6, 12, 24, 48, 96};

        System.out.println("Barisan angka:");
        tampilkanAngka(angka);
    }
}
