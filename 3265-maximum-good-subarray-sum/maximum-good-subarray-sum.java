
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        HashMap<Long, Long> map = new HashMap<>();

        long sum = 0;
        long ans = Long.MIN_VALUE;

        for (int x : nums) {

            long val = x;

            if (map.containsKey(val - k)) {
                ans = Math.max(ans, sum + val - map.get(val - k));
            }

            if (map.containsKey(val + k)) {
                ans = Math.max(ans, sum + val - map.get(val + k));
            }

            map.put(val, Math.min(
                map.getOrDefault(val, Long.MAX_VALUE),
                sum
            ));

            sum += val;
        }

        return ans == Long.MIN_VALUE ? 0 : ans;
    }
}
