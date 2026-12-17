class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {
        long MOD = 1_000_000_007L;
        int n = arr.length;

        // 1. Find normal Kadane's max inside 1 copy + totalSum of 1 copy
        long currentMax = 0, maxSum = 0;
        long totalSum = 0;
        for (int num : arr) {
            totalSum += num;
            currentMax = Math.max(0, currentMax + num);
            maxSum = Math.max(maxSum, currentMax);
        }

        // If only 1 copy exists, no borders can be crossed
        if (k == 1) {
            return (int) (maxSum % MOD);
        }

      
        long prefixSum = 0, maxPrefix = 0;
        for (int i = 0; i < n; i++) {
            prefixSum += arr[i];
            maxPrefix = Math.max(maxPrefix, prefixSum);
        }

       
        long suffixSum = 0, maxSuffix = 0;
        for (int i = n - 1; i >= 0; i--) {
            suffixSum += arr[i];
            maxSuffix = Math.max(maxSuffix, suffixSum);
        }

        
        long crossCopyMax = maxSuffix + maxPrefix;
        if (totalSum > 0) {
            crossCopyMax += (k - 2) * totalSum;
        }

        
        long ans = Math.max(maxSum, crossCopyMax);
        return (int) (ans % MOD);
    }
}
