import java.util.Scanner;

public class AdjacentPairSwap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int st = 0;
        while (st < n - 1) {
            int temp = arr[st];
            arr[st] = arr[st + 1];
            arr[st + 1] = temp;
            st += 2;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
