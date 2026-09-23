import java.util.*;
public class Anagram{
    public static boolean anagram(String s1,String s2){
        char[] arr1=s1.toCharArray();
        char[] arr2=s2.toCharArray();
     
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        String w1=new String(arr1);
        String w2=new String(arr2);
        
        if(w1.equals(w2)){
            return true;
        }
        else{
            return false;
        }

    }
    public static void main(String[] args) {
        String s1="eat";
        String s2="tea";
        System.out.println((anagram(s1,s2))?"Anagram":"Not Anagram");
    }
}