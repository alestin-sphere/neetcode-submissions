class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        final Map<Integer, Integer> frequencyById = new HashMap<>();

        for (var num : nums) {
            frequencyById.merge(num, 1, Integer::sum);
        }

        final PriorityQueue<Map.Entry<Integer, Integer>> maxEntryHeap = new PriorityQueue<>(Map.Entry.<Integer, Integer>comparingByValue().reversed());
        maxEntryHeap.addAll(frequencyById.entrySet());

        final var topKValues = new int[k];
        for (int x = 0; x < k; x++) {
            topKValues[x] = maxEntryHeap.poll().getKey();
        }

        return topKValues;
    }
}
