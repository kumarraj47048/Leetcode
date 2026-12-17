class Solution {
    public int longestSubsequence(int[] arr, int difference) {
        return solve(arr, difference);
    }

    public int solve(int arr[], int difference) {
        int n = arr.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        int ans = 1;

        for (int i = 0; i < n; i++) {
            int x = arr[i];

            int len = map.getOrDefault(x - difference, 0) + 1;

            map.put(x, len);

            ans = Math.max(ans, len);
        }

        return ans;
    }
}