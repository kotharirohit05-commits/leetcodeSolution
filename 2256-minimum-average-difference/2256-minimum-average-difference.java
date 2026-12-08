class Solution {
    class Pair {
        long first;
        int second;
        Pair(long first, int second) {
            this.first = first;
            this.second = second;
        }
    }

    public int minimumAverageDifference(int[] nums) {
        long max = Long.MAX_VALUE;
        long sum = nums[0];
        long[] prefSum = new long[nums.length];
        int n = nums.length;
        Stack<Pair> stack = new Stack<>();
        prefSum[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            sum += nums[i];
            prefSum[i] = nums[i] + prefSum[i - 1];
        }

        long samp = sum / n;
        for (int i = 0; i < nums.length - 1; i++) {
            long ans = Math.abs((prefSum[i] / (i + 1)) - ((sum - prefSum[i]) / (n - i - 1)));
            stack.add(new Pair(ans, i));
        }
        stack.add(new Pair(samp, n - 1));

        int res = 0;
        while (!stack.isEmpty()) {
            long a = stack.peek().first;
            int b = stack.peek().second;
            stack.pop();

            if (a <= max) {
                max = a;
                res = b;
            }
        }
        return res;
    }
}
