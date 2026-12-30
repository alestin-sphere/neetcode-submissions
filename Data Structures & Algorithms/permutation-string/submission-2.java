class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s2.length() < s1.length()) {
            return false;
        }

        final var s1Freq = new int[128];

        for (var letter : s1.toCharArray()) {
            s1Freq[letter]++;
        }

        final var permutation = new int[128];
        
        for (int left = 0, right = 0; right < s2.length(); right++) {
            permutation[s2.charAt(right)]++;

            if (right - left + 1 > s1.length()) {
                permutation[s2.charAt(left)]--;
                left++;
            }

            if (Arrays.equals(permutation, s1Freq)) {
                return true;
            }
        }

        return false;
    }
}
