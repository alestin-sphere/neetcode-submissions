class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        final var anagramByFreq = new HashMap<String, List<String>>();

        for (var str : strs) {
            var freq = new int[128];

            for (var letter : str.toCharArray()) {
                freq[letter]++;
            }

            anagramByFreq.computeIfAbsent(Arrays.toString(freq), f -> new ArrayList<String>()).add(str);
        }

        return new ArrayList<>(anagramByFreq.values());
    }
}
