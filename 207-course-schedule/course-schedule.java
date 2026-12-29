class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int in[]=new int[numCourses];

        for(int i[]:prerequisites){
            in[i[0]]++;
        }

        ArrayList<Integer> graph[]=new ArrayList[numCourses];
        for(int i=0;i<numCourses;i++) graph[i]=new ArrayList<>();
        for(int i[]:prerequisites){
            int v=i[0];
            int u=i[1];
            graph[u].add(v);
        }
        int vis[]=new int[numCourses];
        

        return topo(graph,in,numCourses,vis)==numCourses;
    }

    public int topo(ArrayList<Integer> graph[], int in[], int n, int vis[]){
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(in[i]==0){
                q.add(i);
                vis[i]=1;
            }
        }
        int ct=0;
        while(q.size()>0){
            int curr=q.poll();
            ct++;
            vis[curr]=1;

            for(int i=0;i<graph[curr].size();i++){
                int x=graph[curr].get(i);
                in[x]--;
                if(in[x]==0 && vis[x]==0){
                    q.add(x);

                }
            }
        }
        System.out.println(ct);
        return ct;
    }
}