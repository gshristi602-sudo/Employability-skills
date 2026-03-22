import java.util.Scanner;
public class FactorialProgram {
    static long factorial(int n) {
        if (n < 0) {
            System.out.println("Factorial not defined for negative numbers");
            return -1;
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        long result = factorial(n);
        if (result != -1) {
            System.out.println("Factorial of " + n + " is: " + result);
        }
        sc.close();
    }
}