
import java.util.Scanner;

public class Ten {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num = scan.nextInt();
        
        if(num==0){
        System.out.println("game over");
        return;
        }
        if(!(2<=num && num<=12)){
        System.out.println(" System error;");
        return;
        }
        int num1=(int)(Math.random()*6)+1;
        int num2=(int)(Math.random()*6)+1;
        int total=num1+num2;
        
        if(total==num){
        System.err.println("you Win");
        }else{
            System.out.println("computer win");
        }
        
        
    }
}
