class Pair{
    int node;
    int wt;
    Pair(int n, int w){
        node=n;
        wt=w;
    }
}
class Tuple{
    int node;
    int wt;
    int stps;
    Tuple(int n, int w, int s){
        node=n;
        wt=w;
        stps=s;
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<Pair>> adj  = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<flights.length;i++){
            int u = flights[i][0];
            int v = flights[i][1];
            int wt = flights[i][2];
            adj.get(u).add(new Pair(v, wt));
        }
        Queue<Tuple> q = new LinkedList<>();
        int dis[] = new int[n];
        Arrays.fill(dis, Integer.MAX_VALUE);
        dis[src]=0;
        q.add(new Tuple(src,0,0));
        while(!q.isEmpty()){
            Tuple t = q.poll();
            int node = t.node;
            int wt = t.wt;
            int stps = t.stps;

            if(stps>k){
                continue;
            }

            for(Pair it: adj.get(node)){
                int adjacentNode = it.node;
                int adjacentNodeWt = it.wt;

                if(dis[adjacentNode]>wt+adjacentNodeWt){
                    dis[adjacentNode] = wt+adjacentNodeWt;
                    q.add(new Tuple(adjacentNode,  wt+adjacentNodeWt, stps+1));
                }
            }
        }

        if(dis[dst]==Integer.MAX_VALUE){
            return -1;
        }
        return dis[dst];
    }
}