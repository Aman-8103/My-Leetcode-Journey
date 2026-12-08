class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        int minDiff = Integer.MAX_VALUE;
        int minIndex = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;

            int leftAvg = (int) (leftSum / (i + 1));
            int rightAvg = (i == n - 1) ? 0 : (int) (rightSum / (n - i - 1));

            int currentDiff = Math.abs(leftAvg - rightAvg);
            if (currentDiff < minDiff) {
                minDiff = currentDiff;
                minIndex = i;
            }
        }

        return minIndex;
    }
}
