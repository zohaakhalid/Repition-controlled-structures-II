import java.util.Scanner;
    public class Lab5d{
    static Scanner input = new Scanner(System.in);
    static final int SENTINEL = 0;
      public static void main(String [] args){
      int number;
      int count = 0;
      System.out.println("Enter positive integers " + " ending with " + SENTINEL);
      number = input.nextInt();
      while ( number != SENTINEL){
      count++;
      number = input.nextInt();
      }
      System.out.print("the length of seq is " + count);
  }
 }