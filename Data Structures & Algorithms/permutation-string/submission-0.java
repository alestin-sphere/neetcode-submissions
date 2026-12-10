class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s2.length() < s1.length())
            return false;
        
        final var signature = new int[26];
        final var window = new int[26];

        for (var letter : s1.toCharArray()) {
            signature[letter - 'a']++;
        }

        final var letters = s2.toCharArray();
        int left = 0;

        for (int right = 0; right < s2.length(); right++) {
            window[letters[right] - 'a']++;

            if (right - left + 1 > s1.length()) {
                window[letters[left] - 'a']--;
                left++;
            }

            if (Arrays.equals(window, signature))
                return true;
        }

        return false;
    }
}
