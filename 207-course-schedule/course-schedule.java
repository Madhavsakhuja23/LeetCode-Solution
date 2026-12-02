class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Queue<Integer> q = new LinkedList<>();
        int V = numCourses;
        int e = prerequisites.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<e;i++){
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];
            adj.get(v).add(u);
        }

        int inDegree[] = new int[V];
        for(int i=0;i<V;i++){
            for(int adjacentNode : adj.get(i)){
                inDegree[adjacentNode]++;
            }
        }

        for(int i=0;i<V;i++){
            if(inDegree[i]==0){
                q.add(i);
            }
        }

        int cnt =0;
        while(!q.isEmpty()){
            int node = q.poll();
            cnt++;

            for(int adjacentNode: adj.get(node)){
                inDegree[adjacentNode]--;
                if(inDegree[adjacentNode]==0){
                    q.add(adjacentNode);
                }
            }
        }
        return cnt==V;
    }
}