class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1]; // 1. Total n - k + 1 windows ke max store karne ke liye array
        Deque<Integer> dq = new ArrayDeque<>(); // 2. Indices store karne ke liye Deque (Front hamesha max index)

        for (int r = 0; r < n; r++) { // 3. Right pointer r se poore array par 1 baar chalo
            if (!dq.isEmpty() && dq.peekFirst() <= r - k) { // 4. Kya Front wala index window se bahar (expired) ho gaya?
                dq.pollFirst(); // 5. Haan, toh expired index ko Front se hata do
            }

            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[r]) { // 6. Back par jo bhi nums[r] se chhota ya barabar hai
                dq.pollLast(); // 7. Use Back se kick out kar do (ab kabhi max nahi banega)
            }

            dq.offerLast(r); // 8. Current index r ko Back mein daalo (value nahi, index store karte hain!)

            if (r >= k - 1) { // 9. Jab pehli window (size k) poori ho jaye, tab se har step par record karo
                ans[r - k + 1] = nums[dq.peekFirst()]; // 10. Front index ki value hi current window ka max hai
            }
        }
        return ans; // 11. Saare maximums wala array return karo
    }
}