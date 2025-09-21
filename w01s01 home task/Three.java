
import java.util.Scanner;
// byte → short → int → long → float → double

public class Three {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        
        System.out.println("Enter a int number:");
        int one=scan.nextInt();
        System.out.println("Enter a long number:");
        long two=scan.nextLong();
        System.out.println("Enter a float number:");
        float three=scan.nextFloat();
        float sum = one+ two+three;
        System.out.println("you see all those numbers sum :" + sum);
        
    }
}
