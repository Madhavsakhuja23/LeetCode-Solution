class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int dp[][] = new int[n][amount+1];
        for(int it[]: dp){
            Arrays.fill(it, -1);
        }
        return solve(n-1,coins,amount,dp)==(int)1e9 ? -1:solve(n-1,coins,amount,dp);
    }
    public int solve(int indx, int coins[], int target, int dp[][]){
        if(indx==0){
            if(target%coins[indx]==0){
                return target/coins[indx];
            }
            return (int)1e9;
        }
        if(dp[indx][target]!=-1){
            return  dp[indx][target];
        }
        int notTake = 0+solve(indx-1,coins,target,dp);
        int take = Integer.MAX_VALUE;
        if(coins[indx]<=target){
            take = 1+solve(indx,coins,target-coins[indx],dp);
        }
        return dp[indx][target]=Math.min(take, notTake);
    }
}