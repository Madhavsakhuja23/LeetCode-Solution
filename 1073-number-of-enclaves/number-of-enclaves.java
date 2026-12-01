class Pair{
    int row;
    int col;
    Pair(int r, int c){
        row =r;
        col=c;
    }
}
class Solution {
    public int numEnclaves(int[][] grid) {
        int res = 0;
        int m = grid.length;
        int n = grid[0].length;
        int visited[][] = new int[m][n];
        for(int i=0;i<n;i++){
            if(visited[0][i]==0 && grid[0][i]==1){
                bfs(0,i,grid,visited);
            }

            if(visited[m-1][i]==0 && grid[m-1][i]==1){
                bfs(m-1,i,grid,visited);
            }
        }

        for(int i=0;i<m;i++){
            if(visited[i][0]==0 && grid[i][0]==1){
                bfs(i,0,grid,visited);
            }

            if(visited[i][n-1] ==0 && grid[i][n-1]==1){
                bfs(i,n-1,grid,visited);
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(visited[i][j]==0 && grid[i][j]==1){
                    res++;
                }
            }
        }

        return res;
    }

    public void bfs(int r, int c, int grid[][], int visited[][]){
        visited[r][c]=1;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(r, c));
        while(!q.isEmpty()){
            Pair p = q.poll();
            int row = p.row;
            int col = p.col;

            int mrow[] = {-1,0,1,0};
            int mcol[] ={0,1,0,-1};

            for(int i =0;i<4;i++){
                int nrow = row+mrow[i];
                int ncol = col +mcol[i];

                if(nrow>=0 && ncol>=0 && nrow<grid.length && ncol < grid[0].length && visited[nrow][ncol]==0 && grid[nrow][ncol]==1){
                    visited[nrow][ncol]=1;
                    q.add(new Pair(nrow, ncol));
                }
            }
        }
    }
}