class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;
        int i = 0;
        
        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 3;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                    i++;
                } else {
                    return -1;
                }
            } else {
                i++;
            }
        }
        
        return buckets;
    }
}
