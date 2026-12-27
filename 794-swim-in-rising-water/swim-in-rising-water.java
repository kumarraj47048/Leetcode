class Solution {
    public int swimInWater(int[][] grid) {

        int mx[]=new int[]{-1,0,1,0};
        int my[]=new int[]{0,1,0,-1};

        int low=0;
        int high=2501;
        int ans=2501;

        while(low<=high){
             int mid=(low+high)/2;

             if(bfs(mid,grid,mx,my)){
                ans=mid;
                high=mid-1;
             }
             else low=mid+1;
        }

        return ans;
        
    }
    public boolean bfs(int t, int grid[][], int mx[], int my[]){
        int row=grid.length;
        int col=grid[0].length;
         int vis[][]=new int[row][col];

        Queue<int[]> q=new LinkedList<>();
        if(grid[0][0]<=t){
        q.add(new int[]{0,0});
        vis[0][0]=1;
        }

        while(q.size()>0){
            int curr[]=q.poll();
            int x=curr[0];
            int y=curr[1];
            if(x==row-1 && y==col-1 && grid[x][y]<=t) return true;
            vis[x][y]=1;

            for(int i=0;i<4;i++){
                int newX=x+mx[i];
                int newY=y+my[i];

                if(newX>=0 && newX<row && newY>=0 && newY<col && vis[newX][newY]==0){
                    if(grid[newX][newY]<=t){
                    q.add(new int[]{newX,newY});
                    vis[newX][newY]=1;

                    if(newX==row-1 && newY==col-1) return true;
                    }
                }
            }
            
        }

        return false;
    }
}