import java.util.Scanner;
    public class Lab5e {
      public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      final int SENTINEL = 0;
      
      System.out.print("Enter integers ending with " + SENTINEL + " : ");
      int num = sc.nextInt();
      int max = num;
      while (num != SENTINEL) {
         if (num > max){
            max = num;
          }
         num = sc.nextInt();
       }
     System.out.println("Maximum number in seq is : " + max);
    }
  }
      