class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        final Queue<Integer> minHeap = new PriorityQueue<>();

        for (var num : nums) {
            minHeap.offer(num);
        }

        int prev = minHeap.poll();
        int currStreak = 1;
        int longestStreak = 1;

        while (minHeap.peek() != null) {
            int curr = minHeap.poll();

            if (Math.abs(curr - prev) == 1) {
                ++currStreak;
            } else if (Math.abs(curr - prev) > 1) {
                currStreak = 1;
            }

            prev = curr;
            longestStreak = Math.max(currStreak, longestStreak);
        }

        return longestStreak;
    }
}
