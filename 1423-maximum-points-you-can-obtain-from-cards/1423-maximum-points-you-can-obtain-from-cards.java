class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int totalSum = 0;

        for (int point : cardPoints) {
            totalSum += point;
        }

        // Edge case: if k == n, we must pick every card
        int windowSize = n - k;
        if (windowSize == 0) {
            return totalSum;
        }

        // 1. Build the initial unpicked window of size (n - k)
        int currentWindowSum = 0;
        for (int i = 0; i < windowSize; i++) {
            currentWindowSum += cardPoints[i];
        }

        int minWindowSum = currentWindowSum;

        // 2. Slide the window across the array to find the smallest unpicked chunk
        for (int i = windowSize; i < n; i++) {
            currentWindowSum += cardPoints[i] - cardPoints[i - windowSize];
            minWindowSum = Math.min(minWindowSum, currentWindowSum);
        }

        // 3. Total points minus the smallest unpicked chunk = maximum score
        return totalSum - minWindowSum;
    }
}
