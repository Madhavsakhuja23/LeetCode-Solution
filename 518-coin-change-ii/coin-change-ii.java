class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int dp[][] = new int[n][amount + 1];
        // for(int it[] : dp){
        //     Arrays.fill(it, -1);
        // }

        // return solve(n-1,coins,amount,dp);

        // for (int target = 0; target <= amount; target++) {
        //     if (target % coins[0] == 0) {
        //         dp[0][target] = 1;
        //     }
        // }

        // for (int indx = 1; indx < n; indx++) {
        //     for (int target = 0; target <= amount; target++) {
        //         int notTake = dp[indx - 1][target];
        //         int take = 0;
        //         if (coins[indx] <= target) {
        //             take = dp[indx][target - coins[indx]];
        //         }
        //         dp[indx][target]=take+notTake;
        //     }
        // }
        // return dp[n-1][amount];

        // int prev[] = new int[amount+1];

        // for(int target=0;target<=amount;target++){
        //     if(target%coins[0]==0){
        //         prev[target]=1;
        //     }
        // }

        // for (int indx = 1; indx < n; indx++) {
        //     int curr[] = new int[amount+1];
        //     for (int target = 0; target <= amount; target++) {
        //         int notTake = prev[target];
        //         int take = 0;
        //         if (coins[indx] <= target) {
        //             take = curr[target - coins[indx]];
        //         }
        //        curr[target]=take+notTake;
        //     }
        //     prev= curr;
        // }
        // return prev[amount];

        int prev[] = new int[amount+1];

        for(int target=0;target<=amount;target++){
            if(target%coins[0]==0){
                prev[target]=1;
            }
        }

        for (int indx = 1; indx < n; indx++) {
            for (int target = 0; target <= amount; target++) {
                int notTake = prev[target];
                int take = 0;
                if (coins[indx] <= target) {
                    take = prev[target - coins[indx]];
                }
               prev[target]=take+notTake;
            }
        }
        return prev[amount];
    }


    public int solve(int indx, int coins[], int target, int dp[][]) {
        if (indx == 0) {
            return target % coins[0] == 0 ? 1 : 0;
        }
        if (dp[indx][target] != -1) {
            return dp[indx][target];
        }
        int notTake = solve(indx - 1, coins, target, dp);
        int take = 0;
        if (coins[indx] <= target) {
            take = solve(indx, coins, target - coins[indx], dp);
        }
        return dp[indx][target] = take + notTake;
    }
}