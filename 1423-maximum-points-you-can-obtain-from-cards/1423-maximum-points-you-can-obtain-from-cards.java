class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int currentSum = 0;
        for (int i = 0; i < k; i = i + 1) {
            currentSum = currentSum + cardPoints[i];
        }
        int res = currentSum;
        int rightIndex = cardPoints.length - 1;
        for (int i = k - 1; i >= 0; i = i - 1) {
            currentSum = currentSum - cardPoints[i] + cardPoints[rightIndex];
            rightIndex = rightIndex - 1;
            if (currentSum > res) {
                res = currentSum;
            }
        }
        return res;
    }
}