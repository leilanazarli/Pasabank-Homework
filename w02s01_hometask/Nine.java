
import java.util.Scanner;

public class Nine {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        if(num%2==0 ){
            System.out.println("number is not a prime");
        }
        if(num<=1){
            System.out.println("number is not a prime ");        
        }
        if(num==2){
            System.out.println("number is a prime");
        }
        
         boolean prime=true;
       for (int i = 3; i*i <= num; i+=2) {
           if(num%i==0){
             prime=false;
             break;
           }
        }
        if (prime) {
             System.out.println("number is  a prime");
            
        }else{
             System.out.println("number is not  a prime");
            
        }
    }
}
