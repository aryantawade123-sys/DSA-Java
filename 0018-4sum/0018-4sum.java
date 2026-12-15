class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        Set<List<Integer>> res = new HashSet<>();
        int n = nums.length;
        for (int i = 0; i < n - 3; i++) {
            for (int j = i + 1; j < n - 2; j++) {
                Set<Long> seen = new HashSet<>();
                for (int k = j + 1; k < n; k++) {
                    long fourth = (long) target - nums[i] - nums[j] - nums[k];
                    if (seen.contains(fourth)) {
                        res.add(Arrays.asList(nums[i], nums[j], (int) fourth, nums[k]));
                    }
                    seen.add((long) nums[k]);
                }
            }
        }
        return new ArrayList<>(res);
    }
}
