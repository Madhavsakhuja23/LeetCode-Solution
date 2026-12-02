class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int dp[][] = new int[n][n];
        // for(int it[]: dp){
        //     Arrays.fill(it,Integer.MAX_VALUE);
        // }
        // return solve(0,0,triangle,dp);

        // dp[0][0]=triangle.get(0).get(0);
        int prev[] = new int[triangle.size()];
        prev[0]=triangle.get(0).get(0);
        for(int i=1;i<triangle.size();i++){
            int curr[] = new int[triangle.size()];
            for(int j=0;j<=i;j++){
                int up = Integer.MAX_VALUE;
                int left = Integer.MAX_VALUE;
                if(j<i){
                    up=prev[j];
                }
                if(j-1>=0 && i-1>=0){
                    left = prev[j-1];
                }
                curr[j] = triangle.get(i).get(j) + Math.min(up,left);
            }
            prev=curr;
        }
        int res = Integer.MAX_VALUE;
        // for(int i=0;i<triangle.size();i++){
        //     res = Math.min(res, dp[triangle.size()-1][i]);
        // }
        for(int i=0;i<triangle.size();i++){
            res = Math.min(res, prev[i]);
        }
        return res;
    }
    public int solve(int i, int j, List<List<Integer>> triangle, int dp[][]){
        if(i==triangle.size()-1){
            return triangle.get(i).get(j);
        }
        if(dp[i][j]!=Integer.MAX_VALUE){
            return dp[i][j];
        }
        int same = triangle.get(i).get(j) + solve(i+1,j,triangle,dp);
        int next = triangle.get(i).get(j) + solve(i+1,j+1,triangle,dp); 
        dp[i][j] = Math.min(same, next);
        return dp[i][j];
    }
}