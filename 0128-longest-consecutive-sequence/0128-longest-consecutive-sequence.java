class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int n : nums) set.add(n);

        int best = 0;
        for (int n : set) {
            // Only start counting if 'n' is the VERY FIRST number of a sequence
            if (!set.contains(n - 1)) {
                int count = 1;
                while (set.contains(n + count)) count++;
                best = Math.max(best, count);
            }
        }
        return best;
    }
}
