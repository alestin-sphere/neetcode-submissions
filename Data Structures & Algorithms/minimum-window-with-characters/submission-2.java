class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }

        var window = new int[128];
        var target = new int[128];

        for (var letter : t.toCharArray()) {
            target[letter]++;
        }

        var matches = 0;
        var required = t.chars().distinct().count();

        var len = Integer.MAX_VALUE;
        int[] res = {-1, -1};

        for (int l = 0, r = 0; r < s.length(); r++) {
            var letter = s.charAt(r);
            window[letter]++;

            if (window[letter] == target[letter]) {
                matches++;
            }

            while (matches == required) {
                if (r - l + 1 < len) {
                    res[0] = l;
                    res[1] = r;
                    len = r - l + 1;
                }

                var leftLetter = s.charAt(l);
                window[leftLetter]--;

                if (window[leftLetter] < target[leftLetter]) {
                    matches--;
                }

                l++;
            }
        }

        return len == Integer.MAX_VALUE ? "" : s.substring(res[0], res[1] + 1);
    }
}
