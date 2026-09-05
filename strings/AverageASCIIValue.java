import java.util.*;

public class AverageASCIIValue {
    public static float average(String s) {
        float avg = 0.0f;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int ascii = (int) ch;
            // System.out.print(ascii + " ");
            avg += ascii;
            // System.out.print(avg + " ");
        }
        avg = avg / s.length();
        return avg;
    }

    public static void main(String... hg) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.printf("%.3f", average(s));
    }
}
