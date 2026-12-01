class Solution {
    public int[] reverseArray(int[] nums) {
        reverse(nums, 0);
        return nums;
    }

    public void reverse(int[] nums, int i) {
        if (i >= nums.length / 2) {
            return;
        }

        int temp = nums[i];
        nums[i] = nums[nums.length - 1 - i];
        nums[nums.length - 1 - i] = temp;

        reverse(nums, i + 1);
    }
}