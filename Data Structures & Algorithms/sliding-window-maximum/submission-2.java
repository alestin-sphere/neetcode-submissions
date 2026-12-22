class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        final var output = new int[nums.length - k + 1];
        final var deque = new ArrayDeque<Integer>();

        for (int l = 0, r = 0; r < nums.length; r++) {
            while (!deque.isEmpty() && nums[r] > nums[deque.peekLast()]) {
                deque.pollLast();
            }

            deque.offerLast(r);

            if (l > deque.peekFirst()) {
                deque.pollFirst();
            }

            if (r + 1 >= k) {
                output[l] = nums[deque.peekFirst()];
                l++;
            }
        }

        return output;
    }
}
