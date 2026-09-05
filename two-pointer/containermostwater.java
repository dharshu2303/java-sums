public class containermostwater{
    public static int maxArea(int[] heights){
        int left=0;
        int right=heights.length-1;
        int maxwater=0;
        while(left<right){
            int water=Math.min(heights[left],heights[right])*(right-left);
            maxwater=Math.max(water,maxwater);
            if(heights[left]<heights[right]){
                left++;
            }
            else{
                right--;
            }
            
        }
        return maxwater;
    }
    public static void main(String[] args) {
        int[] heights={1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(heights));
    }
    
}
