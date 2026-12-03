package pertemuan_6;

public class no_2 {
    public static void main(String[] args) {

        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        mobil[1] = "BYD";

        System.out.println("Array setelah diubah:");

        for (int i = 0; i < mobil.length; i++) {
            System.out.println(mobil[i]);
        }
    }
}
