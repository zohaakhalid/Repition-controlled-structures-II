import java.util.Scanner;
     public class Lab5c { 
       public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       System.out.print("Enter number of integers: "); 
       int n = input.nextInt(); 
        int count = 0;
         for (int i = 0; i < n; i++) {
            int num = input.nextInt();
            if (num == 0) {
                count++;
            }
        }
        System.out.println("number of zeroes:" + count);
        input.close();
    }
}