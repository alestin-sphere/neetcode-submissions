class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        final var freqById = new HashMap<Integer, Integer>();
        final var buckets = new ArrayList<List<Integer>>();

        // Need len+1 for cases where all nums are the same
        for (int i = 0; i < nums.length + 1; i++) {
            buckets.add(new ArrayList<>());
        }

        for (var num : nums) {
            freqById.merge(num, 1, Integer::sum);
        }

        for (var entry : freqById.entrySet()) {
            buckets.get(entry.getValue()).add(entry.getKey());
        }

        final var result = new int[k];
        var index = 0;

        for (var x = buckets.size() - 1; x > 0 && index < k; x--) {
            for (var f : buckets.get(x)) {
                result[index] = f;
                index++;

                if (index == k) {
                    return result;
                }
            }
        }

        return result;
    }
}
