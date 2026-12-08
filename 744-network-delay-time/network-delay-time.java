class Pair{
    int node;
    int wt;
    Pair(int n, int w){
        node = n;
        wt=w;
    }
}
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i=0;i<n+1;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<times.length;i++){
            int u = times[i][0];
            int v = times[i][1];
            int wt = times[i][2];

            adj.get(u).add(new Pair(v, wt));
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->Integer.compare(a.wt, b.wt));
        int dis[] = new int[n+1];
        Arrays.fill(dis, Integer.MAX_VALUE);
        pq.add(new Pair(k, 0));
        dis[k]=0;
        while(!pq.isEmpty()){
            Pair curr = pq.poll();
            int node = curr.node;
            int wt = curr.wt;
            if(wt > dis[node]){
                continue;
            }
            for(Pair it: adj.get(node)){
                int adjacentNode = it.node;
                int adjacentNodeWt = it.wt;
                if(dis[adjacentNode]>wt+adjacentNodeWt){
                    dis[adjacentNode] =wt+adjacentNodeWt;
                    pq.add(new Pair(adjacentNode, wt+adjacentNodeWt));
                }
            }
        }
        int res = Integer.MIN_VALUE;
        for(int i=1;i<=n;i++){
            if(dis[i]==Integer.MAX_VALUE){
                return -1;
            }
            res = Math.max(res, dis[i]);
        }
        return res;
    }
}