class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        final var triples = new HashSet<List<Integer>>();
        Arrays.sort(nums);

        for (int target = 0; target < nums.length - 2; target++) {
            int left = target + 1;
            int right = nums.length - 1;

            while (left != right) {
                int sum = nums[left] + nums[right];

                if (sum == -nums[target]) {
                    triples.add(List.of(nums[target], nums[left], nums[right]));
                }
                
                if (sum <= -nums[target]) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return new ArrayList<>(triples);
    }
}
