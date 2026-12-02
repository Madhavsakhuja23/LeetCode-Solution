class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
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
        for(int i =0;i<V;i++){
            for(int adjacentNode: adj.get(i)){
                inDegree[adjacentNode]++;
            }
        }

        for(int i=0;i<V;i++){
            if(inDegree[i]==0){
                q.add(i);
            }
        }

        int res[] = new int[V];
        int cnt = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            res[cnt++]=node;

            for(int adjacentNode: adj.get(node)){
                inDegree[adjacentNode]--;
                if(inDegree[adjacentNode]==0){
                    q.add(adjacentNode);
                }
            }
        }
        if(cnt==V){
            return res;
        }
        return new int[]{};
    }
}