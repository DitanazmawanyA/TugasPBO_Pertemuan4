import java.util.Scanner;

public class no_5 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int baris = 5;
        
        System.out.println("Half Triangle");
        
        for(int i = 1;i <= baris; i++){
            for(int j = 1;j <= baris - i; j++){
                System.out.print(" ");
            }
            for(int j = 1; j <= (2 * i - 1); j++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Full Triangle");
        
        for(int i = 1; i <= baris; i++){
            int bintang;
            
            if(i <= 3){
                bintang = 2 * i - 1;
            }else{
                bintang = 2 * (baris - i) + 1;
            }
            for(int s = 1; s <= (5 - bintang)/2; s++){
                System.out.print(" ");
            }
            for(int j = 1; j <= bintang; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
