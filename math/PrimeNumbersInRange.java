import java.util.Scanner;

public class PrimeNumbersInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        System.out.println();
        boolean isprime = false;
        for (int n = start; n <= end; n++) {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isprime = false;
                    break;
                } else {
                    isprime = true;
                }
            }

            if (isprime) {
                System.out.print(n + " ");
            }
        }
    }
}
