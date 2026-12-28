class Solution {
    public boolean isValid(String s) {
        final var bracketByType = new HashMap<Character, Character>();
        bracketByType.put(')', '(');
        bracketByType.put('}', '{');
        bracketByType.put(']', '[');

        final var parens = new ArrayDeque<Character>();

        for (var bracket : s.toCharArray()) {
            if (bracketByType.containsKey(bracket)) {
                var opening = parens.poll();
                var closing = bracketByType.get(bracket);

                if (opening != closing) {
                    return false;
                }
            } else {
                parens.push(bracket);
            }
        }

        if (parens.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }
}
