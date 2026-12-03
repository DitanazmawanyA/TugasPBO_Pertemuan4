import java.util.Scanner;

public class no_2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int n,angka,total = 0;
        double rataRata;
        
        System.out.print("Masukkan banyak Bilangan: ");
        n = input.nextInt();
        
        for(int i =1;i <= n; i++){
            System.out.print("Bilangan ke-" + i + ": ");
            angka = input.nextInt();
            
            total += angka;
        }
        rataRata = (double) total / n;
        
        System.out.println("Total BIlangan: " + total);
        System.out.println("Rata - rata: " + rataRata);
    }
}
