
import java.util.Scanner;

public class Eleven {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a month number (1-12): ");
        int ay=scan.nextInt();
           switch (ay) {
            case 1:
                System.out.println("Yanvar - 31 gün");
                break;
            case 2:
                System.out.println("Fevral - 28 gün");
                break;
              case 3:
                System.out.println("Mart - 31 gün");
                break;
            case 4:
                System.out.println("Aprel - 30 gün");
                break;
            case 5:
                System.out.println("May - 31 gün");
                break;
            case 6:
                System.out.println("İyun - 30 gün");
                break;
            case 7:
                System.out.println("İyul - 31 gün");
                break;
            case 8:
                System.out.println("Avqust - 31 gün");
                break;
            case 9:
                System.out.println("Sentyabr - 30 gün");
                break;
            case 10:
                System.out.println("Oktyabr - 31 gün");
                break;
            case 11:
                System.out.println("Noyabr - 30 gün");
                break;
            case 12:
                System.out.println("Dekabr - 31 gün");
                break;
                
                
            default:
            System.out.println("1 den 12 qeder eded qeyd etmelisen!");
                break;
           }  
    }
}
