//T.C : O(n^2)
//S.C : O(n)
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n];
        long[] prefixCost = new long[n];

        prefixNums[0] = nums[0];
        prefixCost[0] = cost[0];
        for (int i = 1; i < n; i++) {
            prefixNums[i] = prefixNums[i - 1] + nums[i];
            prefixCost[i] = prefixCost[i - 1] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[n] = 0; //base case

        for (int l = n - 1; l >= 0; l--) {

            long costBeforeStart  = (l > 0) ? prefixCost[l - 1] : 0;
            long remainingCostSum = prefixCost[n - 1] - costBeforeStart;

            long best = Long.MAX_VALUE;
            for (int r = l; r < n; r++) {
                long subarrayCostSum = prefixCost[r] - costBeforeStart;

                long currentCost = prefixNums[r] * subarrayCostSum + k * remainingCostSum;

                best = Math.min(best, currentCost + dp[r + 1]); //solve(r+1)
            }
            dp[l] = best;
        }

        return dp[0]; //solve(0)
    }
}