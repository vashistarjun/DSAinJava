class Solution {
    class Node{
        int row;
        int col;
        Node(int row,int col){
            this.row=row;
            this.col=col;
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m=image.length;
        int n=image[0].length;
        int visited[][] = new int[m][n];
        int oldColor = image[sr][sc];
        image[sr][sc] = color;
        if(oldColor == color) return image;
        Queue<Node> queue = new LinkedList<>();
        int dir[][]= {{-1,0},{0,-1},{0,1},{1,0}};
        queue.add(new Node(sr,sc));
        while(!queue.isEmpty()){
            Node poll= queue.poll();
            int row=poll.row;
            int col=poll.col;
            for(int d[]:dir){
                int r=row+d[0];
                int c=col+d[1];
                if(r>=0 && r<m && c>=0 && c<n  && image[r][c] == oldColor){
                    queue.add(new Node(r,c));
                    image[r][c] = color;
                }
            }
        }
        return image;
    }
}