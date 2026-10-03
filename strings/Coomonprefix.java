import java.util.*;
public class Coomonprefix {

    public static String commonPrefix(String[] strs) {

        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {

            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);

                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }

        return prefix;
    }

    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);

        String[] strs = new String[3];
        for(int i=0;i<3;i++){
            strs[i]=sc.next();
        }

        System.out.println(commonPrefix(strs));
    }
}