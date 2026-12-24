class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int l = 0, maxFruits = 0; 
        Map<Integer, Integer> map = new HashMap<>();
        for (int r = 0; r < n; r++) { 
            int rightFruit = fruits[r];
            map.put(rightFruit, map.getOrDefault(rightFruit, 0) + 1); 
            while (map.size() > 2) { 
                int leftFruit = fruits[l];
                map.put(leftFruit, map.get(leftFruit) - 1); 
                if (map.get(leftFruit) == 0) { 
                    map.remove(leftFruit); 
                }
                l++; 
            }
            maxFruits = Math.max(maxFruits, r - l + 1); 
        }
        return maxFruits;
    }}
