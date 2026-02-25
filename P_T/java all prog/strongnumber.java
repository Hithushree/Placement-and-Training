import java.util.Scanner;

public class strongnumber {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int original = n;
        int sum = 0;
        while (n > 0) {
            int a = n % 10;
            int fact = 1;
            for (int i = 1; i <= a; i++) {
                fact *= i;
            }
            sum += fact;
            n /= 10;

        }
        if (sum == original) {
            System.out.println("Strong");
        } else {
            System.out.println("Weak");
        }


    }
}