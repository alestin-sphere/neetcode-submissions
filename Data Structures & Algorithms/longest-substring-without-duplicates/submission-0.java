class Solution {
    public int lengthOfLongestSubstring(String s) {
        final var window = new HashSet<Character>();
        int left = 0;
        int best = 0;

        for (int right = 0; right < s.length(); right++) {
            while (window.contains(s.charAt(right))) {
                window.remove(s.charAt(left));
                left++;
            }

            window.add(s.charAt(right));
            best = Math.max(best, right - left + 1);
        }

        return best;
    }
}
