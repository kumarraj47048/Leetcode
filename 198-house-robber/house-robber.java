class Solution {
    HashMap<Integer,Integer> map=new HashMap<>();
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        if(n==2) return Math.max(nums[0],nums[1]);
        return solve(nums);

    }
    public int solve(int nums[]){
        int n=nums.length;
        int dp[]=new int[n];

        dp[0]=nums[0];
        
        dp[1]=Math.max(nums[1],nums[0]);

        for(int i=2;i<n;i++){
            int take=nums[i]+dp[i-2];
            int notTake=dp[i-1];

            dp[i]=Math.max(take,notTake);
        }

        return dp[n-1];

    }
    // public int solve(int i, int nums[]){
    //     int n=nums.length;
    //     if(i>=n) return 0;

    //     if(map.containsKey(i)) return map.get(i);

    //     int take= nums[i]+solve(i+2,nums);
    //     int notTake= solve(i+1,nums);

    //     int max=Math.max(take,notTake);
    //     map.put(i,max);
    //     return max;
    // }
}