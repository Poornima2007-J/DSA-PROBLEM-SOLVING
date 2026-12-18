class Solution {
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        
        int case1 = helper(nums, firstLen, secondLen);

        int case2 = helper(nums, secondLen, firstLen);

        return Math.max(case1, case2);
    }

    
    private int helper(int[] nums, int firstLen, int secondLen) {
        int firstSum = 0;
        int secondSum = 0;

        // 1. Build the initial firstLen window [0 ... firstLen - 1]
        for (int i = 0; i < firstLen; i++) {
            firstSum += nums[i];
        }

        // 2. Build the initial secondLen window right after it [firstLen ... firstLen + secondLen - 1]
        for (int i = firstLen; i < firstLen + secondLen; i++) {
            secondSum += nums[i];
        }

        int maxFirstSum = firstSum;                  // Best firstLen window seen so far to the left
        int maxTotal = maxFirstSum + secondSum;      // Best combined sum so far

        // 3. Slide both windows forward one step at a time
        for (int i = firstLen + secondLen; i < nums.length; i++) {
            // Slide secondLen window: add nums[i], drop nums[i - secondLen]
            secondSum += nums[i] - nums[i - secondLen];

            // Slide firstLen window (sits directly before secondLen window):
            // add nums[i - secondLen], drop nums[i - secondLen - firstLen]
            firstSum += nums[i - secondLen] - nums[i - secondLen - firstLen];

            // Update the best firstLen window seen anywhere to the left
            maxFirstSum = Math.max(maxFirstSum, firstSum);

            // Combine the best left firstLen window with the current secondLen window
            maxTotal = Math.max(maxTotal, maxFirstSum + secondSum);
        }

        return maxTotal;
    }
}
