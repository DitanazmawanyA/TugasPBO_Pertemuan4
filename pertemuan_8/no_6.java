package pertemuan_8;

public class no_6 {

    int nilai1;
    int nilai2;
    int nilai3;

    public no_6(int nilai1, int nilai2, int nilai3) {
        this.nilai1 = nilai1;
        this.nilai2 = nilai2;
        this.nilai3 = nilai3;
    }

    public double hitungRataRata() {
        return (nilai1 + nilai2 + nilai3) / 3.0;
    }

    public static void main(String[] args) {

        no_6 data = new no_6(80, 90, 100);

        System.out.println("Nilai 1 = " + data.nilai1);
        System.out.println("Nilai 2 = " + data.nilai2);
        System.out.println("Nilai 3 = " + data.nilai3);
        System.out.println("Rata-rata = " + data.hitungRataRata());
    }
}