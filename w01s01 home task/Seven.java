
import java.util.Scanner;

public class Seven {
    public static void main(String[] args) {
       Scanner scan=new Scanner(System.in);
       
       System.out.println("Enter first number :");
       int first=scan.nextInt();
       System.out.println("Enter second number:");
       int second=scan.nextInt();
       
       int sum=first+second;
       System.out.println(sum);
    }
}
