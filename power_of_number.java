import java.util.Scanner;
public class power_of_number {
     static int power(int base, int exp) {
        if (exp == 0)
            return 1;
        int half = power(base, exp / 2);
        if (exp % 2 == 0)
            return half * half;
        else
            return base * half * half;
    }
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = sc.nextInt();
        int exp = sc.nextInt();
        System.out.println(power(base, exp));
    }
}
