class Pair{
    int row;
    int col;
    Pair(int r, int c){
        row =r;
        col=c;
    }
}
class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int visited[][] = new int[m][n];
        int res =0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(visited[i][j]==0 && grid[i][j]=='1'){
                    res++;
                    bfs(i,j,visited,grid);
                }
            }
        }
        return res;
    }

    public void bfs(int row, int col, int visited[][], char grid[][]){
        visited[row][col]=1;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(row, col));

        while(!q.isEmpty()){
            Pair p =q.poll();
            int r = p.row;
            int c = p.col;

            int mrow[] = {-1,0,1,0};
            int mcol[] = {0,1,0,-1};

            for(int i=0;i<4;i++){
                int nrow = r+mrow[i];
                int ncol = c+mcol[i];

                if(nrow>=0 && ncol>=0 && nrow < grid.length && ncol<grid[0].length && grid[nrow][ncol]=='1'&& visited[nrow][ncol]==0){
                    visited[nrow][ncol]=1;
                    q.add(new Pair(nrow, ncol));
                }
            }
        }
    }
}