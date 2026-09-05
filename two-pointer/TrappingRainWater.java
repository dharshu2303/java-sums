import java.util.*;

public class TrappingRainWater {
    public static int trap(int[] arr, int n) {
        int water = 0;
        for (int i = 0; i < n; i++) {
            int leftmax = arr[i];
            for (int j = 0; j < i; j++) {
                leftmax = Math.max(leftmax, arr[j]);
            }
            int rightmax = arr[i];
            for (int j = i + 1; j < n; j++) {
                rightmax = Math.max(rightmax, arr[j]);
            }
            water += Math.min(leftmax, rightmax) - arr[i];
        }
        return water;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(trap(arr, n));
    }
}
