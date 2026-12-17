class Solution {
    public int[] twoSum(int[] nums, int target) {
        final var indexByCompliment = new HashMap<Integer, Integer>();

		for (int x = 0; x < nums.length; x++) {
			int index = indexByCompliment.getOrDefault(nums[x], -1);

			if (index >= 0) {
				return new int[] { index, x };
			}

			int compliment = target - nums[x];
			indexByCompliment.put(compliment, x);
		}

		return new int[2];
    }
}
