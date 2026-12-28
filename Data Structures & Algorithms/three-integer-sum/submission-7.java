class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        final var triplets = new HashSet<List<Integer>>();
        Arrays.sort(nums);

        for (int cursor = 0; cursor < nums.length - 2; cursor++) {
            // Short circuit, there are no more valid triplets
            if (nums[cursor] > 0)
                break;

            // Skip duplicates
            if (cursor > 0 && nums[cursor] == nums[cursor - 1])
                continue;

            var left = cursor + 1;
            var right = nums.length - 1;

            while (left < right) {
                var result = nums[cursor] + nums[left] + nums[right];

                if (result == 0) {
                    triplets.add(List.of(nums[cursor], nums[left], nums[right]));
                    left++;
                    right--;
                } else if (result < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return new ArrayList<>(triplets);
    }
}
