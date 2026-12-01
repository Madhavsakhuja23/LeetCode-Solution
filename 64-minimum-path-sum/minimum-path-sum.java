class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int dp[][] = new int[m][n];
        for(int it[] :  dp){
            Arrays.fill(it, Integer.MAX_VALUE);
        }
        return solve(0,0,grid,dp);
    }
    public int solve(int i, int j, int grid[][], int dp[][]){
        if(i==grid.length-1 && j==grid[0].length-1){
            return grid[i][j];
        }
        if(i>=grid.length || j>= grid[0].length){
            return Integer.MAX_VALUE;
        }
        if(dp[i][j]!=Integer.MAX_VALUE){
            return dp[i][j];
        }
        int down = solve(i+1,j,grid,dp);
        int right = solve(i,j+1,grid,dp);
        int best = Math.min(down,right);
        return dp[i][j] = grid[i][j]+best;
    }
}