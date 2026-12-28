class Solution {
    public int maxArea(int[] heights) {
        var left = 0;
        var right = heights.length - 1;
        var result = 0;

        while (left < right) {
            var area = (right - left) * Math.min(heights[left], heights[right]);

            if (heights[left] <= heights[right]) {
                left++;
            } else {
                right--;
            }

            result = Math.max(area, result);
        }

        return result;
    }
}
