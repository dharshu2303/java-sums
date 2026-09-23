import java.util.*;
public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
        String word = sc.next();
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (Map.Entry<Character, Integer> e : map.entrySet()) {
            // System.out.println(e.getKey() + " " + e.getValue());
            if (e.getValue() == 1) {
                System.out.println(e.getKey());
                break;
            }
        }
    }
}
