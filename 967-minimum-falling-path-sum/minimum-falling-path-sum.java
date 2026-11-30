class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int res = Integer.MAX_VALUE;
        int dp[][] = new int[n][n];
        // for(int it[]: dp){
        //     Arrays.fill(it, Integer.MAX_VALUE);
        // }
        // for(int i=0;i<n;i++){
        //     res = Math.min(res, solve(0,i,matrix,dp));
        // }
        // return res;

        // for(int j=0;j<n;j++){
        //     dp[0][j] = matrix[0][j];
        // }
        int prev[] = new int[n];
        for(int j=0;j<n;j++){
            prev[j]=matrix[0][j];
        }
        for(int i=1;i<n;i++){
            int curr[] = new int[n];
            for(int j=0;j<n;j++){
                int up = prev[j];
                int upLeft = Integer.MAX_VALUE;
                int upRight = Integer.MAX_VALUE;
                if(j-1>=0) upLeft = prev[j-1];
                if(j+1 <n) upRight = prev[j+1];
                int best = Math.min(up,Math.min(upLeft, upRight));
                curr[j] = matrix[i][j]+best;
            }
            prev = curr;
        }

        for(int j=0;j<n;j++){
            res = Math.min(res,prev[j]);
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