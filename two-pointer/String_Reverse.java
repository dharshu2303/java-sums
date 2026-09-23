import java.util.*;
public class String_Reverse {
    public static String strrev(char[] arr){
        int left=0;
        int right=arr.length-1;
        while(left<right){
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        String neww=new String(arr);
        return neww;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.next();
        char[] arr=word.toCharArray();
        System.out.println(strrev(arr));
    }

}