
import java.util.Scanner;

public class Nine {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number i will change second, minutes , hours:");
        int num=scan.nextInt();
        int second=num;
        int minutes=num/60;
        int hours=minutes/60;
        System.out.println("second: " + second);
        System.out.println("minutes: "+ minutes);
        System.out.println("hours: "+ hours);
        
    }
}
