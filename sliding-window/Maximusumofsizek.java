import java.util.*;
public class Maximusumofsizek {
    public static int maxSum(int[] arr,int k){
        int left=0;
        int sum=0;
        int maxsum=0;
        for(int right=0;right<arr.length;right++){
            sum+=arr[right];
            if(right-left+1==k){
                maxsum=Math.max(sum,maxsum);
                sum-=arr[left];
                left++;
            }
    }
    return maxsum;
}
    public static void main(String[] args) {
        int[] arr={2,5,1,8,3};
        Scanner sc=new Scanner(System.in);
        int k=sc.nextInt();
        System.out.println(maxSum(arr, k));
    }
    
}
