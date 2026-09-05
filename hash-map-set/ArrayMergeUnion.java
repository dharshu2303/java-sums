import java.util.*;

public class ArrayMergeUnion{

    public static int[] merge(int[] arr1, int[] arr2) {
        HashSet<Integer> set = new HashSet<>();
        for (int x : arr1) {
            set.add(x);
        }
        for (int x : arr2) {
            set.add(x);
        }
        int[] ans = new int[set.size()];
        int i = 0;
        for (int x : set) {
            ans[i++] = x;
        }
        return ans;
    }
    public static void main(String... ar) {
        Scanner sc = new Scanner(System.in);
        // first array input
        int n = sc.nextInt();
        int[] arr1 = new int[n];
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }
        // second array input
        int b = sc.nextInt();
        int[] arr2 = new int[b];
        for (int i = 0; i < b; i++) {
            arr2[i] = sc.nextInt();
        }
        int[] ans = merge(arr1, arr2);
        System.out.println(Arrays.toString(ans));
    }
}
