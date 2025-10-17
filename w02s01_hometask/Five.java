
import java.util.Scanner;

public class Five {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        double randomN=Math.random();
         int headcount=0;
         int tailcount=0;
       for (int i = 0; i < n; i++) {
            if (randomN>0.5) {
            // System.out.println("coin head" );
            headcount++;
        }else if(randomN<0.5){
            // System.out.println("coin tail");
            tailcount++;
        }
       }
       System.out.println("head count: " + headcount);
       System.out.println("tail count: " + tailcount);
    }
}
