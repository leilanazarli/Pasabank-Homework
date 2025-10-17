
import java.util.Scanner;

public class Eleven {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter +A number");

        int A = scan.nextInt();
        if (A <= 0) {
            System.err.println("number can be positive ");
            return;
        }
        int secret = (int) (Math.random() * A) + 1;
        // System.out.println("secret" + secret);

        while (scan.hasNextInt()) {

            int guessNum = scan.nextInt();
            if (secret < guessNum) {
                System.err.println("number entered is LOWER");
                continue;
            }
            if (secret > guessNum) {
                System.err.println("number entered is HIGHER");
                continue;
            }
            if (secret == guessNum) {
                System.out.println(" end of file flag." + guessNum);
                return;
            }
        }
        System.out.println("Game terminated (EOF). The number was: " + secret);

    }
}
