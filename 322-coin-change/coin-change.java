class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int dp[][] = new int[n][amount + 1];
        // for(int it[]: dp){
        //     Arrays.fill(it, -1);
        // }
        // return solve(n-1,coins,amount,dp)==(int)1e9 ? -1:solve(n-1,coins,amount,dp);
        // for (int it[] : dp) {
        //     Arrays.fill(it, (int) (1e9));
        // }
        // for (int target = 0; target <= amount; target++) {
        //     if (target % coins[0] == 0) {
        //         dp[0][target] = target / coins[0];
        //     }
        // }

        // for (int i = 1; i < n; i++) {
        //     for (int target = 0; target <= amount; target++) {
        //         int notTake = 0 + dp[i - 1][target];
        //         int take = Integer.MAX_VALUE;
        //         if (coins[i] <= target) {
        //             take = 1 + dp[i][target - coins[i]];
        //         }
        //         dp[i][target] = Math.min(notTake, take);
        //     }
        // }
        // return dp[n - 1][amount]==(int)(1e9)?-1:dp[n - 1][amount];

        // int prev[] = new int[amount+1];
        // Arrays.fill(prev,(int)1e9);
        // for (int target = 0; target <= amount; target++) {
        //     if (target % coins[0] == 0) {
        //         prev[target] = target / coins[0];
        //     }
        // }

        // for (int i = 1; i < n; i++) {
        //     int curr[] = new int[amount+1];
        //     for (int target = 0; target <= amount; target++) {
        //         int notTake = 0 + prev[target];
        //         int take = Integer.MAX_VALUE;
        //         if (coins[i] <= target) {
        //             take = 1 + curr[target - coins[i]];
        //         }
        //         curr[target] = Math.min(notTake, take);
        //     }
        //     prev=curr;
        // }
        // return prev[amount]==(int)(1e9)?-1:prev[amount];

         int prev[] = new int[amount+1];
        Arrays.fill(prev,(int)1e9);
        for (int target = 0; target <= amount; target++) {
            if (target % coins[0] == 0) {
                prev[target] = target / coins[0];
            }
        }

        for (int i = 1; i < n; i++) {
            for (int target = 0; target <= amount; target++) {
                int notTake = 0 + prev[target];
                int take = Integer.MAX_VALUE;
                if (coins[i] <= target) {
                    take = 1 + prev[target - coins[i]];
                }
                prev[target] = Math.min(notTake, take);
            }
        }
        return prev[amount]==(int)(1e9)?-1:prev[amount];
    }

    public int solve(int indx, int coins[], int target, int dp[][]) {
        if (indx == 0) {
            if (target % coins[indx] == 0) {
                return target / coins[indx];
            }
            return (int) 1e9;
        }
        if (dp[indx][target] != -1) {
            return dp[indx][target];
        }
        int notTake = 0 + solve(indx - 1, coins, target, dp);
        int take = Integer.MAX_VALUE;
        if (coins[indx] <= target) {
            take = 1 + solve(indx, coins, target - coins[indx], dp);
        }
        return dp[indx][target] = Math.min(take, notTake);
    }
}