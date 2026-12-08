class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum=0;
         // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int result = 0;

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            // Average of left part
            long leftAvg = prefixSum / (i + 1);

            // Average of right part
            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = (totalSum - prefixSum) / (n - i - 1);
            }

            // Calculate absolute difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Update minimum difference
            if (diff < minDiff) {
                minDiff = diff;
                result = i;
            }
        }

        return result;
    }
}