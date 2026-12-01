class Solution {
    public int[] twoSum(int[] nums, int target) {
        final Map<Integer, Integer> indexByCompliment = new HashMap<>();

        for (int index = 0; index < nums.length; index++) {
            final var complimentIndex = indexByCompliment.get(nums[index]);
            final int compliment = target - nums[index];

            if (complimentIndex == null) {
                indexByCompliment.put(compliment, index);
            } else {
                if (compliment == nums[complimentIndex]) {
                    return complimentIndex <= index ? new int[]{complimentIndex, index} : new int[]{index, complimentIndex};
                }
            }
        }

        return new int[]{0, 0};
    }
}
