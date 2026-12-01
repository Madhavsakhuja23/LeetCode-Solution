class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        // int dp[][] = new int[m][n];
        // for(int it[] :  dp){
        //     Arrays.fill(it, Integer.MAX_VALUE);
        // }
        // return solve(0,0,grid,dp);

        // for(int i=0;i<m;i++){
        //     for(int j=0;j<n;j++){
        //         if(i==0 && j==0){
        //             dp[i][j]=grid[i][j];
        //         }else{
        //             int up = Integer.MAX_VALUE;
        //             int left = Integer.MAX_VALUE;
        //             if(i-1>=0){
        //                 up = dp[i-1][j];
        //             }
        //             if(j-1>=0){
        //                 left = dp[i][j-1];
        //             }
        //             dp[i][j] = grid[i][j] + Math.min(up,left);
        //         }
        //     }
        // }
        // return dp[m-1][n-1];

        int prev[] = new int[n];
        for(int i=0;i<m;i++){
            int curr[] = new int[n];
            for(int j=0;j<n;j++){
                if(i==0 && j==0){
                    curr[j] = grid[i][j];
                }else{
                    int up = Integer.MAX_VALUE;
                    int left = Integer.MAX_VALUE;
                    if(i-1>=0){
                        up = prev[j];
                    }
                    if(j-1>=0){
                        left = curr[j-1];
                    }
                    curr[j] = grid[i][j]+Math.min(up,left);
                }
            }
            prev=curr;
        }
        return prev[n-1];
    }
    // public int solve(int i, int j, int grid[][], int dp[][]){
    //     if(i==grid.length-1 && j==grid[0].length-1){
    //         return grid[i][j];
    //     }
    //     if(i>=grid.length || j>= grid[0].length){
    //         return Integer.MAX_VALUE;
    //     }
    //     if(dp[i][j]!=Integer.MAX_VALUE){
    //         return dp[i][j];
    //     }
    //     int down = solve(i+1,j,grid,dp);
    //     int right = solve(i,j+1,grid,dp);
    //     int best = Math.min(down,right);
    //     return dp[i][j] = grid[i][j]+best;
    // }
}