class Solution {
    public int search(int[] nums, int target) {
        return this.searchHelper(nums, 0, nums.length - 1, target);
    }

    private int searchHelper(int[] nums, int left, int right, int target) {
        if (right >= left) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (target < nums[mid]) {
                return this.searchHelper(nums, left, mid - 1, target);
            }
            return this.searchHelper(nums, mid + 1, right, target);
        }
        return -1;
    }
}
