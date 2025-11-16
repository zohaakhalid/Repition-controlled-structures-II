import java.util.Scanner;
   public class Lab5b {
     public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
   
     System.out.print("Enter an integer: ");
     int n = sc.nextInt();
     int factorial = 1;
     int i = 1;
     while(i<=n) {
        factorial = factorial*i;
       i++;
     }
      System.out.print(factorial);
     }
   }