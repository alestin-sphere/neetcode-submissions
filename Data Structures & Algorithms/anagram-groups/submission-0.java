class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groupsByFrequency = new HashMap<>();

        for (var str : strs) {
            // Doing this since the frequency is being used as a key
            var frequency = new int[26];

            for (var letter : str.toCharArray()) {
                frequency[(int) letter - (int) 'a'] += 1;
            }

            groupsByFrequency.computeIfAbsent(Arrays.toString(frequency), g -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(groupsByFrequency.values());
    }
}
