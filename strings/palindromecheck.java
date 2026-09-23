import java.util.*;
public class palindromecheck {
    public static boolean palindrome(String word){
        char[] arr=word.toCharArray();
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
        boolean ispal=true;
        if (neww.equals(word)){
            return true;
        }
        else{
            return false;
        }

    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.next();
        String res=(palindrome(word))?"Yes":"No";
        System.out.println(res);
    }

}