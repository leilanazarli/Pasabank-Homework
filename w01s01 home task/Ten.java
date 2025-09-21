
import java.util.Scanner;

public class Ten {
    public static void main(String[] args) {
    Scanner scan=new Scanner(System.in);
        System.out.println("Enter a double number: ");
        int num=scan.nextInt();
        if(num>0){
                System.out.println("number is positive: "+ num);
    
        } else if (num<0){
                    System.out.println("number is negative:  " + num);
                    
                }else{
                    System.out.println("number is zero:  " + num);
                }
                
    }
}
