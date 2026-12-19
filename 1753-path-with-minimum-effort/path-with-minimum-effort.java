class Solution {
    public int minimumEffortPath(int[][] heights) {
        int row=heights.length;
        int col=heights[0].length;
        int low=0;
        int high=1000001;

        while(low<high){
            int mid=(low+high)/2;
            if(Bfs(mid,heights)){
                high=mid;
            }else{
                low=mid+1;
            }
        }

       return high;

    }
    public static boolean Bfs(int maxD, int heights[][]){
        int row=heights.length;
        int col=heights[0].length;
        boolean vis[][]=new boolean[row][col];

        int mx[]=new int[]{-1,0,1,0};
        int my[]=new int[]{0,1,0,-1};

        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{0,0});
        vis[0][0]=true;

        while(q.size()>0){
            int curr[]=q.poll();
            int x=curr[0];
            int y=curr[1];

            if(x==row-1 && y==col-1) return true;

            for(int i=0;i<4;i++){
                int newR=x+mx[i];
                int newC=y+my[i];

                if(newR>=0 && newR<row && newC>=0 && newC<col){
                    if(vis[newR][newC]==false && Math.abs(heights[x][y]-heights[newR][newC])<=maxD){
                        q.add(new int[]{newR,newC});
                        vis[newR][newC]=true;
                    }
                }
            }
        }
        return false;
    }
}