class Pair{
    int row;
    int col;
    Pair(int r, int c){
        row=r;
        col=c;
    }
}
class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        int visited[][] = new int[m][n];

        for(int i=0;i<n;i++){
            if(visited[0][i]==0 && board[0][i]=='O'){
                bfs(0,i,board,visited);
            }
            if(visited[m-1][i] ==0 && board[m-1][i]=='O'){
                bfs(m-1,i,board,visited);
            }
        }
        for(int i=0;i<m;i++){
            if(visited[i][0]==0 && board[i][0]=='O'){
                bfs(i,0,board,visited);
            }

            if(visited[i][n-1]==0 && board[i][n-1]=='O'){
                bfs(i,n-1,board,visited);
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(visited[i][j]==0 && board[i][j]=='O'){
                    board[i][j]='X';
                }
            }
        }
    }
    public void bfs(int r, int c, char board[][], int visited[][]){
        visited[r][c]=1;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(r, c));
        while(!q.isEmpty()){
            Pair p = q.poll();
            int row = p.row;
            int col = p.col;

            int mrow[] ={-1,0,1,0};
            int mcol[] ={0,1,0,-1};

            for(int i=0;i<4;i++){
                int nrow = row+mrow[i];
                int ncol = col+mcol[i];

                if(nrow>=0 && ncol>=0 && nrow<board.length && ncol<board[0].length && visited[nrow][ncol]==0 && board[nrow][ncol]=='O'){
                    visited[nrow][ncol]=1;
                    q.add(new Pair(nrow, ncol));
                }
            }
        }
    }
}