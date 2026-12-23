class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        var a = nums1;
        var b = nums2;

        // Ensure 'a' is the shorter array
        if (b.length < a.length) {
            int[] temp = a;
            a = b;
            b = temp;
        }

        // Set the total and half values
        var total = a.length + b.length;
        var half = (total + 1) / 2;

        var lo = 0;
        var hi = a.length;

        while (lo <= hi) {
            // Set the cuts for both arrays
            var aCut = lo + (hi - lo) / 2;
            var bCut = half - aCut;

            // Create the bounds for array 'a'
            var aLeft = aCut > 0 ? a[aCut - 1] : Integer.MIN_VALUE;
            var aRight = aCut < a.length ? a[aCut] : Integer.MAX_VALUE;

            // Create the bounds for array 'b'
            var bLeft = bCut > 0 ? b[bCut - 1] : Integer.MIN_VALUE;
            var bRight = bCut < b.length ? b[bCut] : Integer.MAX_VALUE;

            if (aLeft <= bRight && bLeft <= aRight) {
                if (total % 2 != 0) {
                    return Math.max(aLeft, bLeft);
                }

                return (double) (Math.max(aLeft, bLeft) + Math.min(aRight, bRight)) / 2;
            } else if (aLeft > bRight) {
                hi = aCut - 1;
            } else {
                lo = aCut + 1;
            }
        }

        return -1;
    }
}
