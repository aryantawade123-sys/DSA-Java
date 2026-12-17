class Solution {
    public boolean validPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) 
                return ok(s, l + 1, r) || ok(s, l, r - 1);
            l++; r--;
        }
        return true;
    }
    boolean ok(String s, int l, int r) {
        while (l < r) if (s.charAt(l++) != s.charAt(r--)) return false;
        return true;
    }
}
