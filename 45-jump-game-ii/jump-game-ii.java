class Solution {
    public int jump(int[] nums) {
        int n=nums.length;
        int dp[]=new int[n];
        Arrays.fill(dp,n+1);
        dp[n-1]=0;
       
        for(int i=n-2;i>=0;i--){
           int x=nums[i];
           for(int j=i;j<=i+x && j<n;j++){
               dp[i]=Math.min(dp[i], 1+ dp[j]);
           }
        }
    

    return dp[0];
    }
}