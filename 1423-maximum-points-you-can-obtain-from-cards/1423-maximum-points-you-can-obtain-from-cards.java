
class Solution {
    public int maxScore(int[] cardPoints, int k) {

        int n = cardPoints.length;

        int totalSum = 0;

        // Calculate total sum
        for (int i = 0; i < n; i++) {
            totalSum += cardPoints[i];
        }

        // Window size: cards we don't take
        int windowSize = n - k;

        // If k == n, take all cards
        if (windowSize == 0) {
            return totalSum;
        }

        int sum = 0;

        // Calculate first window sum
        for (int i = 0; i < windowSize; i++) {
            sum += cardPoints[i];
        }

        int minSum = sum;

        // Sliding Window
        for (int i = windowSize; i < n; i++) {

            sum = sum - cardPoints[i - windowSize]
                      + cardPoints[i];

            minSum = Math.min(minSum, sum);
        }

        // Maximum score
        return totalSum - minSum;
    }
}
