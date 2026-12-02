class Solution {

    public String encode(List<String> strs) {
        var sb = new StringBuilder();

        for (var str : strs) {
            sb.append(str.length()).append('#').append(str);
        }

        var encodedString = sb.toString();
        System.out.println(encodedString);
        return encodedString;
    }

    public List<String> decode(String str) {
        int i = 0;
        var decodedStrings = new ArrayList<String>();

        while (i < str.length()) {
            int delimiter = str.indexOf('#', i);
            int len = Integer.parseInt(str.substring(i, delimiter));

            String word = str.substring(delimiter + 1, delimiter + 1 + len);

            decodedStrings.add(word);

            i = delimiter + 1 + len;
        }

        System.out.println(decodedStrings);
        return decodedStrings;
    }
}
