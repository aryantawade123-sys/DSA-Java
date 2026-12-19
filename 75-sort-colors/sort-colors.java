class Solution {
    public void sortColors(int[] nums) {
        // 1. 0, 1, aur 2 ginne ke liye 3 variables banao
        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        // 2. Pass 1: Har index par jaakar count badhao
        for (int j = 0; j < nums.length; j = j + 1) {
            if (nums[j] == 0) {
                count0 = count0 + 1;
            } else if (nums[j] == 1) {
                count1 = count1 + 1;
            } else {
                count2 = count2 + 1;
            }
        }

        // 3. Pass 2: Index 0 se array ko dubara bharna shuru karo
        int i = 0;

        // 4. Pehle saare 0 bharo
        while (count0 > 0) {
            nums[i] = 0;
            i = i + 1;
            count0 = count0 - 1;
        }

        // 5. Uske aage saare 1 bharo
        while (count1 > 0) {
            nums[i] = 1;
            i = i + 1;
            count1 = count1 - 1;
        }

        // 6. Aakhir mein saare 2 bharo
        while (count2 > 0) {
            nums[i] = 2;
            i = i + 1;
            count2 = count2 - 1;
        }
    }
}