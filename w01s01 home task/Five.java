public class Five {
    public static void main(String[] args) {
        int number=128;
        
        System.out.println("10luq say sisteminde:"+Integer.toString(number) );
        System.out.println("16liq say sisteminde:"+Integer.toHexString(number) );
        System.err.println("8lik say sisteminde:" + Integer.toOctalString(number));
        System.err.println("2lik say sisteminde:" + Integer.toBinaryString(number));
        
        float num=15.234f;
        System.out.printf("decimal floating-point: %f\n", num);
        System.out.printf("scientific notation: %e", num);
    }
}
