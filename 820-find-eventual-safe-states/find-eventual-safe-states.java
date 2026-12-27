class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n=graph.length;
        int vis[]=new int[n];
        int pathVis[]=new int[n];
        int safe[]=new int[n];

        List<Integer> ans=new ArrayList<>();

        for(int i=0;i<n;i++){
            check(i,graph,vis,pathVis,safe);
        }

        for(int i=0;i<n;i++){
            if(safe[i]==1) ans.add(i);
        }
        return ans;
    }
    
    public boolean check(int u, int graph[][], int vis[], int pathVis[], int safe[]){

        vis[u]=1;
        pathVis[u]=1;
        safe[u]=0;

        for(int v:graph[u]){
            if(vis[v]==0){
                if(check(v,graph,vis,pathVis,safe)) return true;
            }
            else{
                if(pathVis[v]==1) return true;
            }
        }
        
        safe[u]=1;
        pathVis[u]=0;
        return false;
    }
    
}