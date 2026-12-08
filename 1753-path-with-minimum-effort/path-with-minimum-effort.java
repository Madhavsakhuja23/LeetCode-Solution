class Pair{
    int i;
    int j;
    int dis;
    Pair(int x, int y, int d){
        i=x;
        j=y;
        dis=d;
    }
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        int dis[][] = new int[m][n];
        for(int it[] : dis){
            Arrays.fill(it, Integer.MAX_VALUE);
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->Integer.compare(a.dis,b.dis));
        dis[0][0]=0;
        pq.add(new Pair(0,0,0));
        while(!pq.isEmpty()){
            Pair curr = pq.poll();
            int i = curr.i;
            int j = curr.j;
            int dist = curr.dis;

            if(i==m-1 && j==n-1){
                return dist;
            }

            int di[]={-1,0,1,0};
            int dj[]={0,1,0,-1};
            for(int k=0;k<4;k++){
                int ni = i+di[k];
                int nj= j+dj[k];
                if(ni>=0 && nj>=0 && ni<m && nj<n){
                    int newEffort = Math.max(Math.abs(heights[i][j] -  heights[ni][nj]), dist);
                    if(newEffort<dis[ni][nj]){
                        dis[ni][nj]=newEffort;
                        pq.add(new Pair(ni,nj,dis[ni][nj]));
                    }
                }
            }
        }
        return 0;

    }
}