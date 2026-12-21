class Solution {
    //HashMap<String,Integer> map=new HashMap<>();

    int dp[][]=new int[1001][1001];
    
    public int longestCommonSubsequence(String text1, String text2) {
        char ch1[]=text1.toCharArray();
        char ch2[]=text2.toCharArray();
        for(int i=0;i<=1000;i++){
        Arrays.fill(dp[i],-1);
        }
        return solve(0,0,ch1,ch2);
    }

    public int solve(int i, int j, char ch1[], char ch2[]){
        
        if(i>=ch1.length || j>=ch2.length) return 0;

        //String key=i+","+j;
       // if(map.containsKey(key)) return map.put(key,map.get(key));
        if(dp[i][j]!=-1) return dp[i][j];

        if(ch1[i]==ch2[j]) return 1+solve(i+1,j+1,ch1,ch2);

        int a= solve(i+1,j,ch1,ch2);
        int b= solve(i,j+1,ch1,ch2);
        //map.put(key,Math.max(a,b));
        
        return dp[i][j]=Math.max(a,b);
    }
}