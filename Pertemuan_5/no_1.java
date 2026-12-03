import java.util.Scanner;

public class no_1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int angka,terbesar,terkecil;
        
        System.out.println("Masukkan 10 BIlangan: ");
        System.out.print("Bilangan ke-1: ");
        angka = input.nextInt();
        
        terbesar = angka;
        terkecil = angka;
        
        for(int i = 2;i <= 10; i++){
            System.out.print("Bilangan ke-" + i + ": ");
            angka = input.nextInt();
             
            if(angka > terbesar){
                terbesar = angka;
            }else if(angka < terkecil){
                terkecil = angka;
            }
        }
        System.out.println("BIlangan Terbesar: " + terbesar);
        System.out.println("Bilangan Terkecil: " + terkecil);
    }
}
