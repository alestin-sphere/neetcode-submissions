class Solution {
    public int findMin(int[] nums) {
        var lo = 0;
        var hi = nums.length - 1;

        // We are not removing mid (e.g. we are checking a bounds not checking mid)
        while (lo < hi) {
            var mid = lo + (hi - lo) / 2;

            // This is the boundary we are checking and continuing to
            // shrink the space until all that is left is the lower bound
            if (nums[mid] < nums[hi]) {
                hi = mid;
            } else {
                // This will end up with the minimum value
                lo = mid + 1;
            }
        }

        return nums[lo];
    }
}
