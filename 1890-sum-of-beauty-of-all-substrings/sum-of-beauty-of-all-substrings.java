class Solution {
    public int beautySum(String s) {
        int n=s.length();
        int ct[]=new int[26];
        
        int ans=0;
        for(int i=0;i<n;i++){
             Arrays.fill(ct,0);
            for(int j=i;j<n;j++){
                char c=s.charAt(j);
                ct[c-'a']++;
                ans+=solve(ct);
            }
           
        }
        return ans;
    }

    public int solve(int ct[]){
       int x=0;
       int y=501;
       for(int i:ct) x=Math.max(x,i);
       for(int i:ct){
          if(i>0 && i<y) y=i;
       }

       return x-y;
    }
}