class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int res = Integer.MAX_VALUE;
        int dp[][] = new int[n][n];
        for(int it[]: dp){
            Arrays.fill(it, Integer.MAX_VALUE);
        }
        for(int i=0;i<n;i++){
            res = Math.min(res, solve(0,i,matrix,dp));
        }
        return res;
    }
    public int solve(int i, int j, int matrix[][],int dp[][]){
        if(j>matrix.length-1 || j<0 || i<0 || i>matrix.length){
            return Integer.MAX_VALUE;
        }
        if(i==matrix.length-1){
            return matrix[i][j];
        }
        if(dp[i][j]!=Integer.MAX_VALUE){
            return dp[i][j];
        }
        int down = solve(i+1,j,matrix,dp);
        int downLeft = solve(i+1,j-1,matrix,dp);
        int downRight = solve(i+1,j+1,matrix,dp);
        int best = Math.min(down, Math.min(downLeft, downRight));
        return dp[i][j]=matrix[i][j]+best;
    }
}