import java.util.Scanner;

public class no_7 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int i =0;
        
        System.out.println("i++: ");
        
        while(i < 5){
            System.out.println(i++);
        }
        
        i = 0;
        
        System.out.println("++i: ");
        
        while(i < 5){
            System.out.println(++i);
        }
    }
}
