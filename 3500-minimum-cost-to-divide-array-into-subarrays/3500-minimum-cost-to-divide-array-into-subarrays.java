class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pNum = new long[n + 1];
        long[] pCost = new long[n + 1];
        for (int idx = 0; idx < n; idx++) {
            pNum[idx + 1] = pNum[idx] + nums[idx];
            pCost[idx + 1] = pCost[idx] + cost[idx];
        }

        long[] memo = new long[n + 1];
        Arrays.fill(memo, Long.MAX_VALUE);
        memo[0] = 0L;

        for (int end = 1; end <= n; end++) {
            for (int start = 0; start < end; start++) {
                long subVal = pNum[end] * (pCost[end] - pCost[start]);
                long shiftVal = (long) k * (pCost[n] - pCost[start]);
                memo[end] = Math.min(memo[end], memo[start] + subVal + shiftVal);
            }
        }
        return memo[n];
    }
}
