import java.util.Scanner;

public class PrimeRange {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int start = sc.nextInt();
        int end = sc.nextInt();

        for(int n = start; n <= end; n++) {

            boolean isPrime = true;

            if(n <= 1) {
                isPrime = false;
            } else {

                for(int i = 2; i <= n / 2; i++) {

                    if(n % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if(isPrime) {
                System.out.print(n + " ");
            }
        }
    }
}
