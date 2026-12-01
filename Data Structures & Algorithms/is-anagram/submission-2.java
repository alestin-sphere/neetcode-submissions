class Solution {
    public boolean isAnagram(String s, String t) {
        final Map<Character, Integer> frequencyOfS = new HashMap<>();
        final Map<Character, Integer> frequencyOfT = new HashMap<>();

        for(char charOfS : s.toCharArray()) {
            int currVal = frequencyOfS.getOrDefault(charOfS, 0);
            frequencyOfS.put(charOfS, ++currVal);
        }

        for(char charOfT : t.toCharArray()) {
            int currVal = frequencyOfT.getOrDefault(charOfT, 0);
            frequencyOfT.put(charOfT, ++currVal);
        }

        return frequencyOfS.equals(frequencyOfT);
    }
}
