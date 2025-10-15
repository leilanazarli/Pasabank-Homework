
import java.util.Scanner;

public class Four {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int number =scan.nextInt();
        String num=Integer.toString(number);
        int sum =0;
        int product=1;
        for (int i = 0; i < num.length(); i++) {
            sum+=(num.charAt(i)-'0');
            product*=(num.charAt(i)-'0');
        }
        System.out.println("sum number: " + sum);
        System.out.println("product number: " + product);
        System.out.println("average number: " + sum/product);
        
    }
}
