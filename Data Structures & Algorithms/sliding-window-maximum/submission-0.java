class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        final var output = new int[nums.length - k + 1];
        final var deque = new ArrayDeque<Integer>();

        int l = 0;
        int r = 0;

        while (r < nums.length) {
            while (!deque.isEmpty() && nums[r] > nums[deque.peekLast()]) {
                deque.pollLast();
            }

            deque.offerLast(r);

            if (l > deque.peekFirst()) {
                deque.pollFirst();
            }

            if ((r + 1) >= k) {
                output[l] = nums[deque.peekFirst()];
                l++;
            }

            r++;
        }

        return output;
    }
}
