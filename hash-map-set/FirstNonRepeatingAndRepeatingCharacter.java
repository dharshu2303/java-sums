import java.util.*;

public class FirstNonRepeatingAndRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.next();
        char[] arr = word.toCharArray();
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : arr) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (char ch : arr) {
            if (map.get(ch) == 1) {
                System.out.println("First non repeating char: " + ch);
                break;
            }
        }
        for (char ch : arr) {
            if (map.get(ch) > 1) {
                System.out.println("First Repeating char: " + ch);
                break;
            }
        }
    }
}
