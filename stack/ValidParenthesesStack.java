import java.util.*;

public class ValidParenthesesStack {
    public static boolean isValid(char[] arr) {
        Stack<Character> st = new Stack<>();
        for (char ch : arr) {
            if (ch == '{' || ch == '(' || ch == '[') {
                st.push(ch);
            } else {
                if (st.isEmpty()) {
                    return false;
                }
                char top = st.pop();
                if (ch == ']' && top != '[') {
                    return false;
                }
                if (ch == '}' && top != '{') {
                    return false;
                }
                if (ch == ')' && top != '(') {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }

    public static void main(String[] args) {
        String str = "{()}";
        char[] arr = str.toCharArray();
        System.out.println(isValid(arr));
    }
}
