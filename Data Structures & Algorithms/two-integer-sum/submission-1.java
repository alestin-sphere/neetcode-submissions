class Solution {
    public int[] twoSum(int[] nums, int target) {
        final var indexByCompliment = new HashMap<Integer, Integer>();

		for (int x = 0; x < nums.length; x++) {
			int match = indexByCompliment.getOrDefault(nums[x], -1);

			if (match > -1 && match != x) {
				return match < x ? new int[] {match, x} : new int[] {x, match};
			} else {
				int compliment = target - nums[x];
				indexByCompliment.put(compliment, x);
			}
		}

		return new int[] {0, 0};
    }
}
