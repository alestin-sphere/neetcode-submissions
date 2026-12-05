class Solution {
    public boolean isPalindrome(String s) {
        final var sanitized = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        final var letters = sanitized.toCharArray();

        System.out.println(Arrays.toString(letters));
        
        for (int x = 0, y = letters.length - 1; x <= y; x++, y--) {
            var left = letters[x];
            var right = letters[y];

            if (left != right) {
                return false;
            }
        }

        return true;
    }
}
