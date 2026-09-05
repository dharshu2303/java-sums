//unsorted-returning values

import java.util.*;

public class Threesum {

    public static int[] Three_sum(int[] arr) {
        Arrays.sort(arr);

        for (int i = 0; i < arr.length - 2; i++) {
            int left = i + 1;
            int right = arr.length - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == 0) {
                    return new int[]{arr[i], arr[left], arr[right]};
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }

            }

        }
        return new int[]{};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(Three_sum(arr)));
    }

}
