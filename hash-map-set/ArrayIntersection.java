import java.util.*;

public class ArrayIntersection {
    public static int[] intersection(int[] arr1, int[] arr2) {
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> result = new ArrayList<>();
        for (int x : arr1) {
            set.add(x);
        }
        for (int x : arr2) {
            if (set.contains(x)) {
                result.add(x);
                set.remove(x);
            }
        }
        int[] ans = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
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
        int[] ans = intersection(arr1, arr2);
        System.out.println(Arrays.toString(ans));
    }
}
