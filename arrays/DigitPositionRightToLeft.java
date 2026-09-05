import java.util.*;

public class DigitPositionRightToLeft {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pos = sc.nextInt();
        int n = sc.nextInt();

        int dig = (n / (int) Math.pow(10, pos - 1)) % 10;
        System.out.println(dig);
    }
}
