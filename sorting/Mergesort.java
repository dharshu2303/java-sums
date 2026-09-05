import java.util.*;

public class Mergesort {

    static void mergeSort(int[] arr) {

        if (arr.length <= 1) {
            return;
        }

        int mid = arr.length / 2;

        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);

        mergeSort(left);
        mergeSort(right);

        merge(arr, left, right);
    }

    static void merge(int[] arr, int[] left, int[] right) {

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {

            if (left[i] < right[j]) {
                arr[k] = left[i];
                i++;
                k++;
            } 
            else {
                arr[k] = right[j];
                j++;
                k++;
            }
        }

        while (i < left.length) {
            arr[k] = left[i];
            i++;
            k++;
        }

        while (j < right.length) {
            arr[k] = right[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {

        int[] arr = {2, 5, 7, 1, 6, 3, 4};

        mergeSort(arr);

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}