import java.util.Scanner;
 public class starpattern{
     public static void main(String[]args){
         Scanner star=new Scanner(System.in);
         int number = star.nextInt();
         for (int i = 1; i <= number; i++) {
             for (int j = 1; j <= i+1; j++) {
                 System.out.print(" * ");
             }
             System.out.println();
         }

         star.close();
     } 
     
 }