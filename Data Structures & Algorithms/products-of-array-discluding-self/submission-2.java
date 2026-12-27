class Solution {
    public int[] productExceptSelf(int[] nums) {
        // left
        // 0 = first index
        // 1 = first + second index
        // onwards = left 

        var len = nums.length;
        final var prefix = new int[len];
        final var suffix = new int[len];

        for (var x = 0; x < len; x++) {
            if (x == 0) {
                prefix[x] = 0;
            } else if (x == 1) {
                prefix[x] = nums[0];
            } else {
                prefix[x] = nums[x - 1] * prefix[x - 1];
            }
        }

        for (var y = len - 1; y >= 0; y--) {
            if (y == len - 1) {
                suffix[y] = 0;
            } else if (y == len - 2) {
                suffix[y] = nums[len - 1];
            } else {
                suffix[y] = nums[y + 1] * suffix[y + 1];
            }
        }

        final var results = new int[len];

        for (var i = 0; i < len; i++) {
            if (i == 0 || i == len - 1) {
                results[i] = prefix[i] + suffix[i];
            } else {
                results[i] = prefix[i] * suffix[i];
            }
        }

        return results;
    }
}  
