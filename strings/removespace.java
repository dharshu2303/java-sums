import java.util.*;
public class removespace{
    public static void nonrep(String s){
        String[] arr=s.split(" ");
        String neww="";
        for(String word:arr){
            neww+=word;
        }
        System.out.println(neww);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        nonrep(s);
    }
}