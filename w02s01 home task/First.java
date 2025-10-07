public class First{
    public static void main(String[] args) {
        int fact = Integer.parseInt(args[0]);
        if(fact>0){
        int result=1;
            for (int i=1; i<=fact ; i++) {
           result*=i;
         }
         System.out.println("factorial of that number.: " +result);
        }else{
        System.out.println("error!");
        }
    }
}