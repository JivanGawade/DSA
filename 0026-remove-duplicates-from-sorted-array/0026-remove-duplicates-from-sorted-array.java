import java.util.LinkedHashSet;

class Solution {
    public int removeDuplicates(int[] nums) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int idx = 0;
        for (int num : set) {
            nums[idx++] = num;
        }
        return set.size();
    }
}

