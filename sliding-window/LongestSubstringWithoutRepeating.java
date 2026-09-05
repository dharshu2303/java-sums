import java.util.*;

public class LongestSubstringWithoutRepeating {
    public static int longestsub(String s) {
        int max = 0;
        String substr = "";
        for (int i = 0; i < s.length(); i++) {
            boolean[] seen = new boolean[256];
            for (int j = i; j < s.length(); j++) {
                char ch = s.charAt(j);
                if (seen[ch]) {
                    break;
                } else {
                    seen[ch] = true;
                    if (j - i + 1 > max) {
                        max = j - i + 1;
                        substr = s.substring(i, j + 1);
                    }
                }
            }
        }
        System.out.println(substr);
        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(longestsub(s));
    }
}
