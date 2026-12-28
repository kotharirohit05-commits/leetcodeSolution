class Solution {
    public int reverse(int x) {

        if (x == Integer.MIN_VALUE) {
            return 0;
        }
        
        boolean isNeg = false;
        if(x < 0){
            isNeg = true;
        }
        int num = Math.abs(x);
        
        int revnum = 0;
        while(num > 0){
            int dig = num % 10;
            if (revnum > (Integer.MAX_VALUE - dig) / 10) {
                return 0;
            }
            revnum = (revnum * 10) + dig;
            num /= 10;
        }

        if(revnum > Integer.MAX_VALUE || revnum < Integer.MIN_VALUE){
            return 0;
        }
        if(isNeg){
            return (int) -revnum;
        }
        return (int)revnum;
    }
}