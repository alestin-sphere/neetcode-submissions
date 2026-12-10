class Solution {
    public String minWindow(String s, String t) {
        final var window = new int[128];
        final var target = new int[128];

        for (var letter : t.toCharArray()) {
            target[letter]++;
        }

        int matches = 0;
        int required = (int) t.chars().distinct().count();

        int len = Integer.MAX_VALUE;
        int[] res = {-1, -1};

        for (int r = 0, l = 0; r < s.length(); r++) {
            var letter = s.charAt(r);
            window[letter]++;

            if (window[letter] == target[letter]) {
                matches++;
            }

            while (matches == required) {
                if ((r - l + 1) < len) {
                    len = r - l + 1;
                    res[0] = l;
                    res[1] = r;
                }

                var leftLetter = s.charAt(l);
                window[leftLetter]--;

                if (target[leftLetter] > window[leftLetter]) {
                    matches--;
                }

                l++;
            }
        }

        return len == Integer.MAX_VALUE ? "" : s.substring(res[0], res[1] + 1);
    }
}
