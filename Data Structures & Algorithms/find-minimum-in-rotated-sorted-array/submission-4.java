class Solution {
    public int findMin(int[] nums) {
        if (nums.length == 1)
            return nums[0];

        var lo = 0;
        var hi = nums.length - 1;

        while (lo < hi) {
            var mid = lo + (hi - lo) / 2;

            if (nums[mid] > nums[mid + 1]) {
                return nums[mid + 1];
            } else if (nums[mid] > nums[hi]) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }

        return nums[lo];
    }
}
