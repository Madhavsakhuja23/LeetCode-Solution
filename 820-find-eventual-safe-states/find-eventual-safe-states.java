class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> res = new ArrayList<>();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        int V = graph.length;
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<V;i++){
            for(int it: graph[i]){
                adj.get(i).add(it);
            }
        }

        int visited[] = new int[V];
        int pathVisited[] = new int[V];
        int check[] = new int[V];

        for(int i=0;i<V;i++){
            if(visited[i]==0){
                dfs(i,visited,pathVisited,check,adj);
            }
        }

        for(int i=0;i<V;i++){
            if(check[i]==1){
                res.add(i);
            }
        }
        Collections.sort(res);
        return res;
    }

    public boolean dfs(int src, int visited[], int pathVisited[], int check[],ArrayList<ArrayList<Integer>> adj){
        visited[src]=1;
        pathVisited[src]=1;

        for(int adjacentNode : adj.get(src)){
            if(visited[adjacentNode]==0){
                if(dfs(adjacentNode,visited,pathVisited,check, adj)){
                    return true;
                }
            }
            else if(pathVisited[adjacentNode]==1){
                return true;
            }
        }
        check[src]=1;
        pathVisited[src]=0;
        return false;
    }
}