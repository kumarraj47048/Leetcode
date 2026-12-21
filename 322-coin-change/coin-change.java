class Solution {
    HashMap<Integer,Integer> map=new HashMap<>();
    public int coinChange(int[] coins, int amount) {
        if(solve(coins,amount)==Integer.MAX_VALUE-10) return -1;
        return solve(coins,amount);
    }

    public int solve(int coins[], int left){

        int n=coins.length;

        if(left==0) return 0;
        if(left<0) return Integer.MAX_VALUE-10;

        if(map.containsKey(left)) return map.get(left);

        int min=Integer.MAX_VALUE-10;

        for(int i=0;i<n;i++){
            int val=1+solve(coins, left-coins[i]);
            min=Math.min(min,val);
        }
        map.put(left,min);
        return min;
    }
}