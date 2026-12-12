class Solution {
    public int reductionOperations(int[] nums) {
        int res = 0, sz = nums.length;
        Arrays.sort(nums);
        for (int j = sz - 1; j > 0; --j)
            if (nums[j - 1] != nums[j])
                res += sz - j;
        return res;
    }
}