
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            // Average of left part
            long leftAvg = prefixSum / (i + 1);

            // Remaining elements
            long rightSum = totalSum - prefixSum;

            // Average of right part
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);

            // Calculate absolute difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Update minimum difference
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}
