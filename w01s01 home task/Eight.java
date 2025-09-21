
import java.util.Scanner;

public class Eight {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number:");
        int num1=sc.nextInt();
        System.out.println("enter second number:");
        int num2=sc.nextInt();
        
        int sum=num1+num2;
        int cixma=num1-num2;
        int vurma=num1*num2;
        int bolme= num1/num2;
        int qaliq=num1%num2;
        System.out.println("Toplama : " + sum);
        System.out.println("Cixma : " + cixma);
        System.out.println("Vurma : " + vurma);
        System.out.println("Bolme : " + bolme);
        System.out.println("qaliq : " + qaliq);
        
    }
}
