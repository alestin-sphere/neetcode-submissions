class Solution {

    public String encode(List<String> strs) {
        final var sb = new StringBuilder();

        for (var str : strs) {
            sb.append(str.length());
            sb.append('#');
            sb.append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        final var strs = new ArrayList<String>();
        int i = 0;

        while (i < str.length()) {
            var delimiter = str.indexOf('#', i);
            var len = Integer.parseInt(str.substring(i, delimiter));
            var word = str.substring(delimiter + 1, delimiter + 1 + len);

            strs.add(word);

            i = delimiter + 1 + len;
        }

        return strs;
    }
}
