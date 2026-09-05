import java.util.*;

public class FindUniqueValues {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 1, 3, 7, 2, 7, 9};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> e : map.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }
        System.out.println();
        for (int num : arr) {
            if (map.get(num) == 1) {
                System.out.println("Unique Value: " + num);
            }
        }
    }
}
