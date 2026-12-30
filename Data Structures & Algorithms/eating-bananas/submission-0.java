class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = Integer.MIN_VALUE;
        for (int num: piles) {
            right = Math.max(num, right);
        }
        int result = right;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            long totalTime = 0;
            for (int pile : piles) {
                totalTime = (long) (totalTime + Math.ceil(((double) pile) / mid));
            }
            if (totalTime <= h) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return result;

    }
}
