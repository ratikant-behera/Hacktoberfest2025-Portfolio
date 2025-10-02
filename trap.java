class Solution {
    public int trap(int[] height) {
        int arr1[]=new int[height.length];
        int arr2[]=new int[height.length];
        int max=Integer.MIN_VALUE;
         int max1=Integer.MIN_VALUE;
        for(int i=0;i<arr1.length;i++){
            if(height[i]>max){
                max=height[i];
            }
            arr1[i]=max;
        }
         for(int i=arr2.length-1;i>=0;i--){
            if(height[i]>max1){
                max1=height[i];
            }
            arr2[i]=max1;
        }
        int sum=0;
        for(int i=0;i<height.length;i++)
        {
            sum=sum+Math.min(arr1[i],arr2[i])-height[i];
        }
        return sum;
    }
}
