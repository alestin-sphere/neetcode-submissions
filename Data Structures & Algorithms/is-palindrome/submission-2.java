class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        var characters = s.toCharArray();

        for (int left = 0, right = s.length() - 1; left <= right; left++, right--) {
            if (characters[left] != characters[right]) {
                return false;
            }
        }

        return true;
    }
}
