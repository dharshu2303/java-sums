import java.util.*;

public class StringReversalStack {
    public static String reverse(char[] arr) {
        Stack<Character> st = new Stack<>();
        for (char ch : arr) {
            st.push(ch);
        }
        String neww = "";
        while (!st.isEmpty()) {
            char ch = st.pop();
            neww += ch;
        }
        return neww;
    }

    public static void main(String[] args) {
        String str = "hello dharshini";
        char[] arr = str.toCharArray();
        System.out.println(reverse(arr));
    }
}
