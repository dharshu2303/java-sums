import java.util.*;

public class CountUniqueCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.next().toLowerCase();
        String ans = "";
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            if (ans.indexOf(ch) == -1) {
                ans += ch;
            }
        }
        // System.out.println(ans);
        System.out.println(ans.length());
    }
}
