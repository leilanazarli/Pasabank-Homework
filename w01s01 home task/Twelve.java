
import java.util.Scanner;

public class Twelve {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter a leap year  number");
        int number=scan.nextInt();
        int num=number%4;
        int num1=number%100;
        int num3=number%400;
        
        if(num==0 && num1!=0 ){
            System.out.println("this is leap year" );
        }else if(num3==0){
         System.out.println("this is leap year");
        }
        else{
         System.out.println("this is not leap year");
         
        }
    }
}
