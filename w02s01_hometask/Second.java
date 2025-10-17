
import java.util.Scanner;

public class Second {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a= scan.nextInt();
        int b=scan.nextInt();
        int sum=0;
        int start;
        int end;
        if (a<b) {
            start=a;
            end=b;
        }else{
            start=b;
            end=a;
        }
        for (int i = start+1; i < end; i++) 
            if (i%2!=0) 
               sum+=i; 
        
        System.out.println("odd number sum: " +sum);
    }
}
