class Solution {
    public int longestStrChain(String[] words) {
        int n=words.length;
       

        int dp[]=new int[n+1];
        Arrays.fill(dp,1);
        dp[0]=0;
        
        Arrays.sort(words, (a,b)->a.length()-b.length());
        for(int i=1;i<=n;i++){
            for(int j=1;j<i;j++){
                if(compare(words[i-1], words[j-1]) && dp[j]+1>dp[i]){
                    dp[i]=dp[j]+1;
                }
            }
        }


        int max=0;
        for(int i=1;i<=n;i++) max=Math.max(max,dp[i]);

        return max;
    }

    public boolean compare(String a, String b){

        int diff=a.length()-b.length();
        diff=Math.abs(diff);

        if(diff!=1) return false;

        int ct=0;

        int p1=0;
        int p2=0;

        while(p1<a.length() && p2<b.length()){

            if(a.charAt(p1)!=b.charAt(p2)){
                ct++;
                p1++;
            }else{
                p1++;
                p2++;
            }
        }

        ct+= a.length()-p1+b.length()-p2;
        
        System.out.println(a+","+b+","+ct);
        return ct==1;
    }
}