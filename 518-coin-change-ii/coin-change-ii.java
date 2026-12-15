class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int dp[][] = new int[n][amount+1];
        for(int it[] : dp){
            Arrays.fill(it, -1);
        }

        return solve(n-1,coins,amount,dp);
    }
    public int solve(int indx, int coins[], int target, int dp[][]){
        if(indx==0){
            return target%coins[0]==0?1:0;
        }
        if(dp[indx][target]!=-1){
            return dp[indx][target];
        }
        int notTake = solve(indx-1,coins,target,dp);
        int take = 0;
        if(coins[indx]<=target){
            take = solve(indx,coins,target-coins[indx],dp);
        }
        return dp[indx][target]=take+notTake;
    }
}