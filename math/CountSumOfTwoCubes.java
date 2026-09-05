import java.util.Scanner;

public class CountSumOfTwoCubes {
    public static int calculation(int[] arr) {
        int n = arr.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            int num = arr[i];
            boolean found = false;
            for (int x = 1; x * x * x <= num && !found; x++) {
                for (int y = 1; y * y * y <= num; y++) {
                    if (x * x * x + y * y * y == num) {
                        count++;
                        found = true;
                        break;
                    }
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(calculation(arr));
    }
}
