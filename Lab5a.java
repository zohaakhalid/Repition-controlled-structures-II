import java.util.Scanner;
   public class Lab5a {
     public static void main(String[] args) {
     Scanner console = new Scanner(System.in);
     System.out.print("Enter two integers: ");
     int a = console.nextInt();
     int b = console.nextInt();
     
       int i = a;
       while (i<=b) {
         System.out.print(i + " " );
         i++;
       }
          }
    }