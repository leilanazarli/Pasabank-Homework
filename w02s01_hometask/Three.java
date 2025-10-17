
import java.util.Scanner;

public class Three {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter  numbers: ");
        int sum=0 , count=0 ;
        while (scan.hasNextInt()) {
            int num= scan.nextInt();
            sum+=num;
            count++;
        }
        if (count==0) {
            System.out.println(" error not input entered");
        }else{
        System.out.println("average all numbers: " +sum/count);
        }
    }
}
