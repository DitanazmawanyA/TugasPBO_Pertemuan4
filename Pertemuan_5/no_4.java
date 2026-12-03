import java.util.Scanner;

public class no_4 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int n;
        int angka = 1;
        int total = 0;;
        
        System.out.print("Masukkan Banyak Angka: ");
        n = input.nextInt();
        
        for(int i = 1; i <= n;i++){
            System.out.print(angka + " ");
            total += angka;
            angka += 2;
        }
        System.out.println();
        System.out.println("Total Penjumlahan: " + total);
    }
}
