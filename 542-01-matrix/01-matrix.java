class Pair{
    int row;
    int col;
    int distance;
    Pair(int r, int c, int d){
        row=r;
        col=c;
        distance=d;
    }
}
class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int res[][] = new int[m][n];
        int visited[][] = new int[m][n];
        Queue<Pair> q = new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]==0){
                    q.add(new Pair(i,j,0));
                    visited[i][j]=1;
                }
            }
        }
        while(!q.isEmpty()){
            Pair p = q.poll();
            int row = p.row;
            int col = p.col;
            int distance = p.distance;

            res[row][col]=distance;

            int mrow[] = {-1,0,1,0};
            int mcol[] = {0,1,0,-1};

            for(int i=0;i<4;i++){
                int nrow = row+mrow[i];
                int ncol = col+mcol[i];

                if(nrow>=0 && ncol>=0 && nrow<m && ncol<n && visited[nrow][ncol]==0){
                    visited[nrow][ncol]=1;
                    q.add(new Pair(nrow,ncol,distance+1));
                }
            }
        }
        return res;
    }
}