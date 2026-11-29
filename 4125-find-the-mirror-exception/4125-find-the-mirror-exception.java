class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int x : nums){
            set.add(x);
        }
        for(int i = 0; i < nums.length; i++){
            if(!set.contains(Integer.parseInt(reverse(nums[i])))){
                return nums[i];
            }
        }
        return -1;
    }
    private String reverse(int num){
        String s = String.valueOf(num);
        StringBuilder sb = new StringBuilder();
        for(int i = s.length() - 1; i >= 0; i--){
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}