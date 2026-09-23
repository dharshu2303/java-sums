import java.util.*;
public class countwords{
    public static void nonrep(String s){
        String[] arr=s.split(" ");
        System.out.println(arr.length);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        nonrep(s);
    }
}