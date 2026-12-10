class Solution {
    public int maxArea(int[] height) {
       int maxWater =0;
       int L=0,R=height.length-1;
       while(L < R){
        int width=R-L;
        int h=Math.min(height[L],height[R]);
        maxWater=Math.max(maxWater,width*h);
        if(height[L]<height[R]){
        L++;
       } else  {
        R--;
       }}
       return maxWater;
    }
}