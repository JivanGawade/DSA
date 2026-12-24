class Solution {
    public long maxScore(int[] nums, int x) {
        long even = nums[0] % 2 == 0 ? nums[0] : nums[0] - x;
        long odd  = nums[0] % 2 != 0 ? nums[0] : nums[0] - x;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                even = Math.max(even, odd - x) + nums[i];
            } else {
                odd = Math.max(odd, even - x) + nums[i];
            }
        }
        return Math.max(even, odd);
    }
}
