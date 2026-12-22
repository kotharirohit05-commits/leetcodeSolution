import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinctCount = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (freq[idx] == 0) {
                distinctCount++;
            }
            freq[idx]++;
        }

        if (distinctCount <= k) {
            return 0;
        }

        Arrays.sort(freq);

        int deletions = 0;
        int toRemove = distinctCount - k;
        int startIdx = 26 - distinctCount;

        for (int i = 0; i < toRemove; i++) {
            deletions += freq[startIdx + i];
        }

        return deletions;
    }
}
