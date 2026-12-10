package DS.DP.knapsack.zeroByOne.a06TargetSum;

public class TargetSum {
    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        // Fixes 2 and 3: impossible cases
        if (Math.abs(target) > sum || (sum + target) % 2 != 0) {
            return 0;
        }

        int s1 = (sum + target) / 2;
        return findSubset(nums, s1);
    }

    public int findSubset(int[] nums, int target) {
        int[][] dp = new int[nums.length + 1][target + 1];

        dp[0][0] = 1; // Fix 1: only the base case

        for (int i = 1; i < nums.length + 1; i++) {
            for (int j = 0; j < target + 1; j++) { // Fix 1: start from 0
                if (nums[i - 1] <= j) {
                    dp[i][j] = dp[i - 1][j - nums[i - 1]] + dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[nums.length][target];
    }
}
