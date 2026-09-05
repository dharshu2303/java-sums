import java.util.*;

public class FirstMissingLowercaseCharacter {
    public static String missingchar(String s) {
        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (s.indexOf(ch) == -1) {
                System.out.println(ch);
                break;
            }
        }
        return "";
    }

    public static void main(String... hg) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(missingchar(s));
    }
}
