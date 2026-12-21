class Solution {
    public int trap(int[] height) {
        var result = 0;
        var left = 0;
        var lMax = 0;
        var right = height.length - 1;
        var rMax = 0;

        while (left < right) {
            lMax = Math.max(height[left], lMax);
            rMax = Math.max(height[right], rMax);
            result += (lMax - height[left]) + (rMax - height[right]);

            if (lMax < rMax) {
                left++;
            } else {
                right--;
            }
        }

        return result;
    }
}
