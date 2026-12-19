class Solution {
    public int minimumEffortPath(int[][] heights) {
        int row=heights.length;
        int col=heights[0].length;

        int minD[][]=new int[row][col];
         
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->(a[0]-b[0]));
        
        for(int i=0;i<row;i++) Arrays.fill(minD[i],Integer.MAX_VALUE);
        int mx[]=new int[]{-1,0,1,0};
        int my[]=new int[]{0,1,0,-1};
        
        minD[0][0]=0;
        pq.add(new int[]{0,0,0});
        
        while(pq.size()>0){
         int curr[]=pq.poll();
         int dis=curr[0];
         int x=curr[1];
         int y=curr[2];
         int currH=heights[x][y];
         
         if(x==row-1 && y==col-1) return dis;
         
         for(int i=0;i<4;i++){
            int newR=x+mx[i];
            int newC=y+my[i];
            
            if(newR>=0 && newR<row && newC>=0 && newC<col){
               int newEffort= Math.max(dis, Math.abs(currH-heights[newR][newC]));
               
               if(newEffort<minD[newR][newC]){
                  minD[newR][newC]=newEffort;
                  pq.add(new int[]{newEffort,newR,newC});
               }
             }
         }
        }

     return Integer.MAX_VALUE;
        
    }
}