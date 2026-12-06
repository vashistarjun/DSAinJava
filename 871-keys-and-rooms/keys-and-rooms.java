class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Queue<Integer> queue  = new LinkedList<>();
        queue.add(0);
        int visited[]= new int[rooms.size()];
        visited[0]=1;
        while(!queue.isEmpty()){
            int poll = queue.poll();
            for(int i=0;i<rooms.get(poll).size();i++){
                int key = rooms.get(poll).get(i);
                if(visited[key]==0){
                    queue.add(key);
                    visited[key]=1;
                }
            }
        }
        for(int x: visited) {
            if(x==0) return false; 
        }
        return true;
    }
}