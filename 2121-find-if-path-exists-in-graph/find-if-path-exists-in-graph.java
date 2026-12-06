class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int u= edges[i][0];
            int v= edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int visited[]= new int[n];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(source);
        visited[source]=1;
        while(!queue.isEmpty()){
            int poll= queue.poll();
            for( int nei: adj.get(poll)){
                if(visited[nei]==0){
                    visited[nei]=1;
                    queue.add(nei);
                }
            }
        }
        return visited[destination] == 1 ? true : false;
    }
}