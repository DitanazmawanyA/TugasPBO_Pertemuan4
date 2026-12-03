package pertemuan_6;

public class no_1 {
    public static void main(String[] args) {

        int[] angka1 = {10, 20, 30, 40, 50};

        int[] angka2 = new int[5];
        angka2[0] = 10;
        angka2[1] = 20;
        angka2[2] = 30;
        angka2[3] = 40;
        angka2[4] = 50;

        int[] angka3 = {10, 20, 30, 40, 50};

        System.out.println("Array 1:");
        for (int i = 0; i < angka1.length; i++) {
            System.out.println(angka1[i]);
        }

        System.out.println("Array 2:");
        for (int i = 0; i < angka2.length; i++) {
            System.out.println(angka2[i]);
        }

        System.out.println("Array 3:");
        for (int i = 0; i < angka3.length; i++) {
            System.out.println(angka3[i]);
        }
    }
}