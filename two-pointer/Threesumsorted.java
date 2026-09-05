//sorted-returning indices summing target

import java.util.*;
public class Threesumsorted {
    public static int[] Three_sum(int[] arr,int target) {
        for (int i = 0; i < arr.length - 2; i++) {
            int left = i + 1;
            int right = arr.length - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == target) {
                    return new int[]{i, left, right};
                } else if (sum < target) {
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
        int target = sc.nextInt();
        Arrays.sort(arr);
        System.out.println(Arrays.toString(Three_sum(arr, target)));
    }

}
