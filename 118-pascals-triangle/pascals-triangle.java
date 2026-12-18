class Solution {
    public List<List<Integer>> generate(int numRows) {
        // 1. Saari rows store karne ke liye main list 'res' banao
        List<List<Integer>> res = new ArrayList<>();

        // 2. Outer loop: 0 se numRows-1 tak har ek row banao
        for (int i = 0; i < numRows; i++) {
            // 3. Row ko (i + 1) size ke '1's se pehle hi bhar do (edges automatically 1 ban gaye!)
            List<Integer> row = new ArrayList<>(Collections.nCopies(i + 1, 1));

            // 4. Sirf beech ke elements (j = 1 se i-1 tak) ko pichli row ke sum se update karo
            for (int j = 1; j < i; j++) {
                row.set(j, res.get(i - 1).get(j - 1) + res.get(i - 1).get(j));
            }
            // 5. Bani hui row ko main list 'res' mein add karo
            res.add(row);
        }
        // 6. Final Pascal's Triangle return karo
        return res;
    }
}