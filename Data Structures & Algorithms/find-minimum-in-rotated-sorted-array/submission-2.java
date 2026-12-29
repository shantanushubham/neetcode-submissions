class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int left = 0;
        int right = n - 1;
        int minSoFar = nums[0];

        while (left <= right) {
            if (nums[left] < nums[right]) {
                minSoFar = Math.min(minSoFar, nums[left]);
                break;
            }
            int mid = left + (right - left) / 2;
            minSoFar = Math.min(minSoFar, nums[mid]);
            if (nums[mid] >= nums[left]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return minSoFar;
    }
}
