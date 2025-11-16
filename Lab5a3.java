import java.util.Scanner;
public class Lab5a3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of integers: ");
        int N = input.nextInt();
        int sum = 0;
        
        for (int i = 0; i < N; i++) {
            int num = input.nextInt();
            sum += num;
        }
        
        System.out.println(sum);
        input.close();
    }
}