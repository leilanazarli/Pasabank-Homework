
import java.util.Scanner;

public class Thirteen {
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        System.out.println("enter a 3 digit number (maybe negative number): ");
        
        int num= scan.nextInt();
        num= Math.abs(num);
        
        String numstr=Integer.toString(num);
        int sum=0;
        int product=1;
        for(int i=0 ; i<numstr.length() ; i++){
        int digit=numstr.charAt(i)-'0';
          sum+=digit;
          product*=digit;
        }
        System.out.println("sum all number : " +sum );
        System.out.println("product all number: " + product);
        System.out.println("average all number : " + (double) sum/numstr.length());
        
    }
}
