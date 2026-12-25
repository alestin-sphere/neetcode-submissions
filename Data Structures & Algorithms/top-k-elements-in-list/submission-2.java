class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        final var freqById = new HashMap<Integer, Integer>();

        for (var x = 0; x < nums.length; x++) {
            freqById.merge(nums[x], 1, Integer::sum);
        }

        final var maxHeap = new PriorityQueue<Map.Entry<Integer, Integer>>(Collections.reverseOrder(Map.Entry.<Integer, Integer>comparingByValue()));
        maxHeap.addAll(freqById.entrySet());

        final var results = new int[k];

        for (var y = 0; y < k; y++) {
            results[y] = maxHeap.poll().getKey();
        }

        return results;
    }
}
