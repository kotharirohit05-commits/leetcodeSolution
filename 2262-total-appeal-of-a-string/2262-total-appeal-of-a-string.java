
class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);
        
        long totalAppeal = 0;
        
        for (int i = 0; i < n; i++) {
            int charIdx = s.charAt(i) - 'a';
            long leftChoices = i - lastPos[charIdx];
            long rightChoices = n - i;
            
            totalAppeal += leftChoices * rightChoices;
            lastPos[charIdx] = i;
        }
        
        return totalAppeal;
    }
}
