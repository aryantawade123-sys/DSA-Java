class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int minSize = Integer.MAX_VALUE, l = 0, currSum = 0;
        for(int r=0; r<n; r++){
            currSum += nums[r];
            while(currSum >= target){
                minSize = Math.min(minSize, r - l + 1);
                currSum -= nums[l];
                l++;
            }
        }
        return (minSize == Integer.MAX_VALUE) ? 0 : minSize;
    }
}