import java.util.*;

public class ShortestPalindromePrefixToAppend {
    public static boolean isPalindrome(char[] arr, int left, int right) {
        while (left < right) {
            if (arr[left] != arr[right]) {
                return false;
            } else {
                left++;
                right--;
            }
        }
        return true;
    }

    public static String palindromeconvert(String input) {
        int n = input.length();
        char[] arr = input.toCharArray();
        for (int i = 0; i < n; i++) {
            if (isPalindrome(arr, i, n - 1)) {
                if (i == 0) {
                    return null;
                } else {
                    String ans = "";
                    for (int j = i - 1; j >= 0; j--) {
                        ans += arr[j];
                    }
                    return ans;
                }
            }
        }
        return "";
    }

    public static void main(String... ar) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        System.out.println(palindromeconvert(input));
    }
}
