class Solution {
    public int characterReplacement(String s, int k) {
        final var counts = new int[128];
        var maxFreq = 0;
        var best = 0;

        for (int left = 0, right = 0; right < s.length(); right++) {
            counts[s.charAt(right)]++;
            maxFreq = Math.max(counts[s.charAt(right)], maxFreq);

            while ((right - left + 1) - maxFreq > k) {
                counts[s.charAt(left)]--;
                left++;
            }

            best = Math.max(right - left + 1, best);
        }

        return best;
    }
}
