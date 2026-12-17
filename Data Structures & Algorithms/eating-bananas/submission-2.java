class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int lo = 1;
        int hi = Arrays.stream(piles).max().orElse(0);

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;

            if (hoursNeeded(piles, mid) <= h) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }

    // TODO: should switch to long? to avoid overflow
    private int hoursNeeded(int[] piles, int k) {
        int hrs = 0;

        // TODO: actually, can just use the else clause; no if needed
        for (var pile : piles) {
            if (pile <= k) {
                hrs++;
            } else {
                hrs += Math.ceilDiv(pile, k);
            }
        }

        return hrs;
    }
}
