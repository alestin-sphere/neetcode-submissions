class Solution {
    public int lengthOfLongestSubstring(String s) {
        final var indexByChar = new HashMap<Character, Integer>();

        var left = 0;
        var longest = 0;

        for (int right = 0; right < s.length(); right++) {
            if (indexByChar.containsKey(s.charAt(right))) {
                // This allows skipping directly to the duplicate char
                // rather than evicting from the end up until the char.
                // And the max is used to avoid extra processing of
                // evicting stale entries from the map
                left = Math.max(indexByChar.get(s.charAt(right)) + 1, left);
            }

            // Puts the next value into the window
            indexByChar.put(s.charAt(right), right);

            // Tracks the longest running window
            longest = Math.max(right - left + 1, longest);
        }

        return longest;
    }
}
