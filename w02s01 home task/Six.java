
import java.util.Scanner;

public class Six {
   public static void main(String[] args) {
       Scanner scan= new Scanner(System.in);
       double randomN= Math.random();
       if (randomN<0.125) {
         System.out.println("zer : 1");
        } 
        else if(randomN<0.25){
            System.out.println("zer : 2");
        }
        else if(randomN<0.375){
            System.out.println("zer : 3");
        }
        else if(randomN<0.5){
            System.out.println("zer : 4");
        }
        else if(randomN<0.75){
            System.out.println("zer : 5");
        }
        else if(randomN<1){
            System.out.println("zer : 6");
        }
}
}
