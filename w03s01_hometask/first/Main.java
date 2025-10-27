package w03s01_hometask.first;

import java.awt.Point;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
        PointArray[] arr=new PointArray[4];
       
        for (int i = 0; i < arr.length; i++) {
         Scanner scan=new Scanner(System.in);
       System.out.println("enter x: ");
       int x=scan.nextInt();
       System.out.println("enter y: ");
       int y=scan.nextInt();
         arr[i]=new PointArray(x, y);
        }
        PointArray left =arr[0];
        PointArray right =arr[0];
        PointArray top =arr[0];
        PointArray bottom =arr[0];
        for (int i = 0; i < arr.length; i++) {
         PointArray p=arr[i];
         
         if (p.x<left.x) {
             left=p;
         }
         if (p.x>right.x) {
             right=p;
         }
         if (p.y>top.y) {
             top=p;
         }
         if (p.y<bottom.y) {
             bottom=p;
         }
          
      }
      System.out.println("arrays"+Arrays.toString(arr));
      System.out.println("left"+left);
      System.out.println("right"+right);
      System.out.println("bottom"+bottom);
      System.out.println("top"+top);
         
   }
    
}
