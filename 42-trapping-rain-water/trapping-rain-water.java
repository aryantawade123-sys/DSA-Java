class Solution {
    public int trap(int[] h) {
        int l = 0, r = h.length - 1, lMax = 0, rMax = 0, res = 0;
        while (l < r) {
            lMax = Math.max(lMax, h[l]);
            rMax = Math.max(rMax, h[r]);
            res += (lMax < rMax) ? lMax - h[l++] : rMax - h[r--];
        }
        return res;
    }
}
