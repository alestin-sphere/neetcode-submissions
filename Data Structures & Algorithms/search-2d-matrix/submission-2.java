class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        var m = matrix.length;
        var n = matrix[0].length;
        var lo = 0;
        var hi = m * n - 1;

        while (lo <= hi) {
            var mid = lo + (hi - lo) / 2;
            var value = matrix[mid / n][mid % n];

            if (value == target) {
                return true;
            } else if (value < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return false;
    }
}
