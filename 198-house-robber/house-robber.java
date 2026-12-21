class Solution {
    HashMap<Integer,Integer> map=new HashMap<>();
    public int rob(int[] nums) {
        int n=nums.length;
        return solve(0,nums);

    }
    public int solve(int i, int nums[]){
        int n=nums.length;
        if(i>=n) return 0;

        if(map.containsKey(i)) return map.get(i);

        int take= nums[i]+solve(i+2,nums);
        int notTake= solve(i+1,nums);

        int max=Math.max(take,notTake);
        map.put(i,max);
        return max;
    }
}