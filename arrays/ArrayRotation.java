public class ArrayRotation {
    public static void main(String[] args) {
        // 1. Left rotation by 1 position
        System.out.println("1. Left rotation by 1 position:");
        int[] arr1 = {1, 2, 3, 4, 5};
        int first = arr1[0];

        for (int i = 0; i < arr1.length - 1; i++) {
            arr1[i] = arr1[i + 1];
        }

        arr1[arr1.length - 1] = first;

        for (int x : arr1) {
            System.out.print(x + " ");
        }
        System.out.println("\n");

        // 2. Right rotation by 1 position
        System.out.println("2. Right rotation by 1 position:");
        int[] arr2 = {1, 2, 3, 4, 5};
        int last = arr2[arr2.length - 1];

        for (int i = arr2.length - 1; i > 0; i--) {
            arr2[i] = arr2[i - 1];
        }

        arr2[0] = last;

        for (int x : arr2) {
            System.out.print(x + " ");
        }
        System.out.println("\n");

        // 3. Rotate by k positions (Left rotation by k)
        System.out.println("3. Left rotation by k positions:");
        int[] arr3 = {1, 2, 3, 4, 5};
        int k = 2;

        for (int r = 0; r < k; r++) {
            int firstK = arr3[0];

            for (int i = 0; i < arr3.length - 1; i++) {
                arr3[i] = arr3[i + 1];
            }

            arr3[arr3.length - 1] = firstK;
        }

        for (int x : arr3) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
