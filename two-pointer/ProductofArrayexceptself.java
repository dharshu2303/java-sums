import java.util.Arrays;

public class ProductofArrayexceptself {
    public static int[] prodarr(int[] arr){
        int[] result=new int[arr.length];
        int product=1;
        for(int i=0;i<arr.length;i++){
            result[i]=product;
            product*=arr[i];
        }
        product=1;
        for(int i=arr.length-1;i>=0;i--){
            result[i]*=product;
            product*=arr[i];
        }
        return result;

    }
    public static void main(String[] args) {
        int[] arr={2,4,1,6};
        System.out.println(Arrays.toString(prodarr(arr)));
    }
    
}
