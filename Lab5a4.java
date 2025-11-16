import java.util.Scanner;
public class Lab5a4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of integers: ");
        int N = input.nextInt();
        int sum = 0;
        
        for (int i = 1; i <= N; i++) {
            sum += i * i * i; // cube of i
        }
        
        System.out.println("sum of cubes: " +sum);
        input.close();
    }
}