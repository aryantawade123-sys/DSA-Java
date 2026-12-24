class Solution {
    public int totalFruit(int[] fruits) {
        int l=0,r=0,MaxLen=0;
        HashSet<Integer> set=new HashSet<>();
        for (r=0;r<fruits.length;r++){
            set.add(fruits[r]);
            if(set.size()>2){
                l=r;
                set.clear();
                set.add(fruits[r]);
                set.add(fruits[r-1]);
                while(l>0 && set.contains(fruits[l-1])){
                    l--;
                }
            }
            MaxLen=Math.max(MaxLen,r-l+1);
        }
        return MaxLen;
    }
}