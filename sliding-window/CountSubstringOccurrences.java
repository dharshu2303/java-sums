import java.util.*;

public class CountSubstringOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.next();
        String target = sc.next();
        int count = 0;
        for (int i = 0; i <= word.length() - target.length(); i++) {
            String temp = word.substring(i, i + target.length());
            if (temp.equals(target)) {
                count++;
            }
        }
        System.out.println(count);
    }
}
