package w03s01_hometask.second;

public class MathDemo {
    public static int min(int a, int b){
        return (a>b) ?b :a;
    }
    public static int max(int a, int b){
        return (a>b) ?a :b;
    }
    public static int sum(int[] arr){
        int total=0;
        for ( int i:arr ) {
            total +=i;
            
        }
        return total;
    }
    public static float mean(int[] arr){
        return (float) sum(arr) / arr.length;
    }
    public static int factorial(int n){
        int total=1;
        for (int i = 2; i <= n; i++) {
           total*=i;
            
        }
        return total ;
    }
}
