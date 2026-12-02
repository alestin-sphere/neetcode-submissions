class Solution {
    public int[] productExceptSelf(int[] nums) {
        var prefixes = new int[nums.length];
        var suffixes = new int[nums.length];

        for (var x = 0; x < nums.length; x++) {
            if (x == 0) {
                prefixes[x] = 0;
            } else if (x == 1) {
                prefixes[x] = nums[x - 1];
            } else {
                prefixes[x] = prefixes[x - 1] * nums[x - 1];
            }
        }

        for (var y = nums.length - 1; y >= 0; y--) {
            if (y == nums.length - 1) {
                suffixes[y] = 0;
            } else if (y == nums.length - 2) {
                suffixes[y] = nums[nums.length - 1];
            } else {
                suffixes[y] = suffixes[y + 1] * nums[y + 1];
            }
        }

        var products = new int[nums.length];
        
        for (var z = 0; z < nums.length; z++) {
            if (z == 0 || z == nums.length - 1) {
                products[z] = prefixes[z] + suffixes[z];
            } else {
                products[z] = prefixes[z] * suffixes[z];
            }
        }

        // System.out.println(Arrays.toString(prefixes));
        // System.out.println(Arrays.toString(suffixes));
        // System.out.println(Arrays.toString(products));

        return products;
    }
}  
