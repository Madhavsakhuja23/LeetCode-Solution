class Solution {
    public int uniquePathsWithObstacles(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int dp[][] = new int[m][n];
        // for(int it[]: dp){
        //     Arrays.fill(it, -1);
        // }
        // return solve(m-1,n-1,grid, dp);
        int prev[] = new int[n];
        for(int i=0;i<m;i++){
            int curr[] = new int[n];
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    curr[j] =0;
                    continue;
                }
                if(i==0 && j==0){
                    curr[j]=1;
                    continue;
                }
                int up =0;
                int left =0;
                if(i>0){
                    up= prev[j];
                }
                if(j>0){
                    left = curr[j-1];
                }
                curr[j] = up+left;
            }
            prev=curr;
        }
        return prev[n-1];
    }
    public int solve(int i, int j,int grid[][], int dp[][]){
        if(i<0 || j<0){
            return 0;
        }
        if(grid[i][j]==1){
            return dp[i][j]=0;
        }
        if(i==0 && j==0){
            return 1;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int up = solve(i-1,j,grid,dp);
        int left = solve(i,j-1,grid,dp);
        return dp[i][j] = up+left;
    }
}