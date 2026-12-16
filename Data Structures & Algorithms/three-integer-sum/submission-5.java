class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        final var triplets = new HashSet<List<Integer>>();
        Arrays.sort(nums);

        for (int cursor = 0; cursor < nums.length - 2; cursor++) {
            // Short circuit condition
            if (nums[cursor] > 0)
                break;

            // Skip duplicates
            if (cursor > 0 && nums[cursor] == nums[cursor - 1])
                continue;

            int left = cursor + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[cursor] + nums[left] + nums[right];

                if (sum > 0) {
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    triplets.add(List.of(nums[cursor], nums[left], nums[right]));
                    left++;
                    right--;
                }
            }
        }

        return new ArrayList<>(triplets);
    }
}
