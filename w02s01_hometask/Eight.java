
import java.util.Scanner;

public class Eight {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a lot of number : ");
        double min =Double.POSITIVE_INFINITY;
        double max= Double.NEGATIVE_INFINITY;
            if(!scan.hasNextDouble()){
                System.out.println("error no invalid!");
            }else{
                while (scan.hasNextDouble()) {
            double num=scan.nextDouble();
                if (num>max) 
                max=num;
                 if (num<min) 
                 min=num;
                }
            }
            
        System.out.println("min = " + min);
        System.out.println("max = " + max);   
        }
}
