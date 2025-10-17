
import java.util.Scanner;

public class Seven {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter a number  : ");
        int n= scan.nextInt();
       
         for (int i = 0; i < n; i++) {
             while (true) { 
                double x=2*Math.random()-1;
                double y=2*Math.random()-1;
                if (x*x+y*y<=1) {   
                System.out.println("x , y : "+x+y);
                break;
                }
             }
         }
    }
}
