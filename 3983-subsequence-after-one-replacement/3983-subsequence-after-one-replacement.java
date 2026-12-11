import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        int[] pref = new int[n];
        Arrays.fill(pref, m);
        int j = 0;
        for (int i = 0; i < m && j < n; i++) {
            if (t.charAt(i) == s.charAt(j)) {
                pref[j] = i;
                j++;
            }
        }
        
        if (j == n) {
            return true;
        }
        
        int[] suff = new int[n];
        Arrays.fill(suff, -1);
        j = n - 1;
        for (int i = m - 1; i >= 0 && j >= 0; i--) {
            if (t.charAt(i) == s.charAt(j)) {
                suff[j] = i;
                j--;
            }
        }
        
        for (int i = 0; i < n; i++) {
            int leftBound = (i == 0) ? -1 : pref[i - 1];
            int rightBound = (i == n - 1) ? m : suff[i + 1];
            
            if (leftBound < m && rightBound > -1 && leftBound + 1 < rightBound) {
                return true;
            }
        }
        
        return false;
    }
}
