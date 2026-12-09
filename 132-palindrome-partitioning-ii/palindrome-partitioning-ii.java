
class Solution {
    HashMap<String,Integer> map=new HashMap<>();
    public int minCut(String s) {
        int n = s.length();
        int dp[][]=new int[n+2][n+2];
        for(int i=0;i<n;i++) dp[i][i]=1;
        char ch[]=s.toCharArray();

        // for(int i=0;i<n-1;i++){
        //     for(int j=i+1;j<n;j++){
        //         if(dp[i+1][j-1]==1 && ch[i]==ch[j]){
        //             dp[i][j]=1;
        //         }else{
        //             dp[i][j]=0;
        //         }
        //     }
        // }

        for(int len=2;len<=n;len++){

            for(int i=0;i+len<=n;i++){

                int j=i+len-1;

                if(ch[i]==ch[j]){
                    if(len==2 || dp[i+1][j-1]==1){
                        dp[i][j]=1;
                    }
                }
            }
        }

        return solve(0, 0, s, dp);
    }

    public int solve(int i, int j, String s, int dp[][]) {
        int n = s.length();

        if (i == n) return 0;
        if (j == n) return n + 1;

        String key=i+","+j;
        if(map.containsKey(key)) return map.get(key);

        int ans = n + 1;

        // Extend current substring
        ans = Math.min(ans, solve(i, j + 1, s, dp));

        // Make a partition if palindrome
       // if (check(s.substring(i, j + 1))) {
          if (dp[i][j]==1) {

            if (j == n - 1) {
                ans = 0;
            } else {
                ans = Math.min(ans,
                    1 + solve(j + 1, j + 1, s,dp));
            }
        }
        map.put(key,ans);
        return ans;
    }

    public boolean check(String s) {
        int l = 0, r = s.length() - 1;

        while (l < r) {
            if (s.charAt(l) != s.charAt(r))
                return false;

            l++;
            r--;
        }

        return true;
    }
}
