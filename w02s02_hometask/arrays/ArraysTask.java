package w02s02_hometask.arrays;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;
import javax.xml.namespace.QName;

public class ArraysTask {
    //task 1
    public static void main(String[] args) {
              Scanner scan=new Scanner(System.in);
            //   task 1
    //     int[] numbers=new int[5];
    
    //         for(int i=0 ; i<numbers.length ; i++){
    //             numbers[i]=1;
    //             // System.out.println(numbers[i]);
    //         }
    //         int i=0;
    //         while (i<numbers.length) { 
    //             // System.out.println(numbers[i]);
    //             i++;   
    //             }
    //         for (int a : numbers) {
    //             // System.out.println(a);
    //         }  
    //    // c and d 
    //     float[] numberfloat=new float[10];
        
  
        
    //     float userfloat=scan.nextFloat();
        
    //     for(int a=0 ;a< numberfloat.length ; a++){
    //       numberfloat[a]=userfloat ;
    //     //    System.out.println(userfloat);
    //     }
    //     int b=0;
    //     while (b<numberfloat.length) {
    //         numberfloat[b]=userfloat;
    //         // System.out.println(userfloat);
    //         b++;
    //     }
    //     for(float e : numberfloat){
    //         // System.out.println(e);
    //         // e++;
    //     }
        
    //     //task 2
    //         // System.out.println("enter a number: ");
    //         int n=scan.nextInt();
            
    //         int[] number=new int[n];
    //         // System.out.println(n+ " eded daxil edin: " );
    //         for(int c=0; c<number.length ; c++){
    //             number[c]=scan.nextInt();
    //         }
    //         int sum =0;
    //         for(int c=0 ; c<number.length;c++){
    //            sum+= number[c];
    //         }
    //         // System.out.println("sum"+ sum);
    //         // System.out.println("average"+ sum/number.length);
        
        //task 3 
        // System.out.println("enter a number:");
        // int a=scan.nextInt();
        
        // int[] numberX=new int[a];
        // System.out.println("enter a array:[ ] "+a + " this size");
        // for (int s = 0; s < numberX.length; s++) {
        //     numberX[s]=scan.nextInt();
            
        // }
        // System.out.println("enter a number what you found:");
        // int x=scan.nextInt();
        // boolean found=true;
        // for (int e= 0; e < numberX.length; e++) {
        
        //   if(x==numberX[e]){
        //         found=false;
        //         break;
        //   } 
        // }
        // if(!found){
        //     System.out.println("Found ");
            
        // }else{
        //     System.out.println("error, Not found!");
        //     }
        
        //task 4
        
        // System.out.println("enter a number ");
        // int numberE=scan.nextInt();
        // System.out.println("where x should be inserted");
        // int indexE=scan.nextInt();
        
        // int[] nums={2,4,5,6,7};
        // for (int i = 0; i > indexE; i--) {
        //     nums[i]=nums[i-1];
        // }
        // nums[indexE]=numberE;
        // System.out.println("show array" + Arrays.toString(nums));
        
        //task 5
        // System.out.println("enter a index position: ");
        // int[] nums={2,4,5,6,7};
        
        // int indexPosition=scan.nextInt();
        // for (int i = indexPosition; i < nums.length-1; i++) {
            
        //     nums[i]=nums[i+1];
            
        // }
        // nums[nums.length-1]=0;
        // System.out.println("show array: " + Arrays.toString(nums));
        
        //task 6
        //    int[] numberSort={3,2,5,4,7,6};
        //    for (int i = 0; i < numberSort.length-1; i++) {
        //         for (int a = 0; a < numberSort.length-i-1; a++) {
        //        if(numberSort[a]<numberSort[a+1]){
        //             int tempdes=numberSort[a];
        //             numberSort[a]=numberSort[a+1];
        //             numberSort[a+1]=tempdes;
                    
        //        }
          
        //        }
        //    }
        //     System.out.println("array show dessending: " +Arrays.toString(numberSort));
           
        //    for (int i = 0; i < numberSort.length-1; i++) {
        //        for (int a = 0; a < numberSort.length-i-1; a++) {
        //            if(numberSort[a]>numberSort[a+1]){
        //                int tempassen=numberSort[a];
        //                numberSort[a]=numberSort[a+1];
        //                numberSort[a+1]=tempassen;
        //             }
        //         }
        //     }
        //    System.out.println("array show assending: " +Arrays.toString(numberSort));
        
        // task 7
        //    int[] numberReversed={3,2,5,4,7,6};
        //    int [] numreverse=new int [numberReversed.length];
           
           
        //    for (int i = 0; i < numberReversed.length; i++) {
        //        numreverse[i]=numberReversed[numberReversed.length -1-i];
               
        //    }
           
        //    System.out.println("array reversed: " + Arrays.toString(numreverse));
       
    }
    

}
