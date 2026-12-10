package DS.DP.knapsack.unbounded.coinChange.coinChange1;

class MinNoOfCoins {
    public int coinChange(int[] coins, int amount) {

        int[][] dp = new int[coins.length+1][amount+1];

        // Initialize impossible amounts to infinity so they don't get selected as valid solutions.
        for(int j=0; j<amount+1; j++){
            dp[0][j] = Integer.MAX_VALUE-1;
        }

        for(int i=1; i<coins.length+1; i++){
            for(int j=1; j<amount+1; j++){
                if(coins[i-1]<=j){
                    // Choose the minimum between including the current coin (unlimited reuse) and excluding it.
                    dp[i][j] = Math.min(1 + dp[i][j-coins[i-1]] , dp[i-1][j]);
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[coins.length][amount] == Integer.MAX_VALUE - 1
                ? -1 : dp[coins.length][amount];    }
}