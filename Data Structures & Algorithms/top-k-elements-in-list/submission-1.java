class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        final var count = new HashMap<Integer, Integer>();
        final var freq = new ArrayList<List<Integer>>();

        for (int i = 0; i < nums.length + 1; i++) {
            freq.add(new ArrayList<>());
        }

        for (var num : nums) {
            count.merge(num, 1, Integer::sum);
        }

        for (var entry : count.entrySet()) {
            freq.get(entry.getValue()).add(entry.getKey());
        }

        final var result = new int[k];
        int index = 0;

        for (int i = nums.length; i > 0 && index < k; i--) {
            // NOTE: need this because there can be multiple numbers with the same freq.
            for (var num : freq.get(i)) {
                result[index++] = num;

                if (index == k) {
                    return result;
                }
            }
        }

        return result;
    }
}
