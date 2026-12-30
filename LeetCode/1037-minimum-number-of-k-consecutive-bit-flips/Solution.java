class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length;
        int[] flip = new int[n];;
        int count = 0;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (i >= k) {
                count ^= flip[i - k];
            }
            if (nums[i] == count) {
                if (i + k > n) {
                    return -1;
                }
                count ^= 1;
                flip[i] = 1;
                ans++;
            }
        }
        return ans;
    }
}