import java.util.*;

public class DigitPositionLeftToRight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pos = sc.nextInt();
        int n = sc.nextInt();
        int count=String.valueOf(n).length();
        /*int count = 0;
        int temp = n;
        while (temp > 0) {
            count++;
            temp /= 10;
        }*/
        int dig = (n /(int)Math.pow(10, count - pos)) % 10;
        System.out.println(dig);
    }
}
