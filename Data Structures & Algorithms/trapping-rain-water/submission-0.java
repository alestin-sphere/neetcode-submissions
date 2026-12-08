class Solution {
    public int trap(int[] height) {
        int sumTotal = 0;
        
        for (int left = 0; left < height.length - 1; left++) {
            if (height[left] == 0) {
                continue;
            }

            int currHeight = height[left];
            int matchHeight = 0;
            int matchIndex = -1;

            int right = left + 1;

            while (right < height.length && height[right] < currHeight) {
                if (matchHeight < height[right]) {
                    matchHeight = height[right];
                    matchIndex = right;
                }
                
                right++;
            }

            if (right < height.length) {
                matchHeight = height[right];
                matchIndex = right;
            }

            if (matchIndex == -1) {
                continue;
            }

            int total = (matchIndex - left - 1) * Math.min(currHeight, matchHeight);

            for (int i = left + 1; i < matchIndex; i++) {
                total -= height[i];
            }

            sumTotal += total;

            left = matchIndex - 1;
        }

        return sumTotal;
    }
}
