class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int dp[][] = new int[n][n];
        for(int it[]: dp){
            Arrays.fill(it,Integer.MAX_VALUE);
        }
        return solve(0,0,triangle,dp);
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