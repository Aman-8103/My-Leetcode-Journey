import java.util.Arrays;

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        
        // left[i]: length of longest arithmetic subarray ending at index i
        int[] left = new int[n];
        // right[i]: length of longest arithmetic subarray starting at index i
        int[] right = new int[n];
        
        Arrays.fill(left, 2);
        Arrays.fill(right, 2);
        left[0] = 1;
        right[n - 1] = 1;
        
        // 1. Build prefix lengths
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }
        
        // 2. Build suffix lengths
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }
        
        // Since n >= 4, changing 1 element always guarantees a subarray of at least length 3
        int ans = 3;
        
        // 3. Evaluate replacing each element at index i
        for (int i = 0; i < n; i++) {
            // Option A: Extend only the left subarray
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // Option B: Extend only the right subarray
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // Option C: Bridge left and right subarrays by replacing nums[i]
            if (i > 0 && i < n - 1) {
                int gap = nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    int diff = gap / 2;
                    int len = 3; // nums[i - 1], modified nums[i], nums[i + 1]
                    
                    if (i > 1 && nums[i - 1] - nums[i - 2] == diff) {
                        len += left[i - 1] - 1;
                    }
                    if (i < n - 2 && nums[i + 2] - nums[i + 1] == diff) {
                        len += right[i + 1] - 1;
                    }
                    ans = Math.max(ans, len);
                }
            }
        }
        
        return ans;
    }
}
