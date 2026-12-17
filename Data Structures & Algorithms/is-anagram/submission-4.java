class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        final var freqByCharOfS = new HashMap<Character, Integer>();

		for (var letter : s.toCharArray()) {
			freqByCharOfS.merge(letter, 1, Integer::sum);
		}

		final var freqByCharOfT = new HashMap<Character, Integer>();

		for (var letter : t.toCharArray()) {
			freqByCharOfT.merge(letter, 1, Integer::sum);
		}

		return freqByCharOfS.equals(freqByCharOfT);
    }
}
