class Solution {
    public int splitArray(int[] nums, int k) {

        int ttlsum = 0;
        int l = 0;
        for(int x : nums){
            ttlsum += x;
            l = Math.max(l, x);
        }

        int h = ttlsum;

        while(l <= h){

            int mid = l + ( h - l ) / 2;
            int ans = helper(nums, mid);
            if(ans > k){
                l = mid + 1;
            }else{
                h = mid - 1;
            }

        }

        return l;

    }

    private int helper(int[] nums, int mid){

        int res = 0;
        int grp = 1;
        for(int i = 0; i < nums.length; i++){
            if(res + nums[i] <= mid ){
                res += nums[i];
            }else{
                grp++;
                res = nums[i];
            }
        }

        return grp;

    }

}