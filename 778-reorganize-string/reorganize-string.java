class Solution {
    public String reorganizeString(String s) {
        return solve(s);
    }

    public static String solve(String s){
 
     int n=s.length();
     char ch[]=s.toCharArray();

     int ct[]=new int[26];
     for(char c:ch) ct[c-'a']++;

     PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->(b[1]-a[1]));
     
     String ans="";
     
     for(int i=0;i<26;i++){
         if(ct[i]>0)
         pq.add(new int[]{i,ct[i]}); 
     }

     while(pq.size()>0){

      int curr[]=pq.poll();
      
      char currC= (char)(curr[0]+'a');
      
      if(ans.length()>0 && ans.charAt(ans.length()-1)==currC){
          
           if(pq.size()==0) return "";
           
           int next[]=pq.poll();
           ans+=(char)(next[0]+'a');
           next[1]--;

           if(next[1]>0) pq.add(next);
           pq.add(curr);
      }else{
           
           ans+=currC;
           curr[1]--;
           if(curr[1]>0) pq.add(curr);
       }
}     
     
     
     return ans;

}
}