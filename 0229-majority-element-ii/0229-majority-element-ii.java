class Solution {
    public List<Integer> majorityElement(int[] nums) {
        
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int min = nums.length / 3;
        for(int x : map.keySet()){
            int freq = map.get(x);
            if(freq > min){
                ans.add(x);
            }
        }

        return ans;
    }
}