class Solution {
    public int evalRPN(String[] tokens) {
        final var stack = new ArrayDeque<Integer>();
        var result = 0;

        for (var token : tokens) {
            if (token.equals("+")) {
                stack.push(stack.pop() + stack.pop());
            } else if (token.equals("-")) {
                var b = stack.pop();
                var a = stack.pop();
                stack.push(a - b);
            } else if (token.equals("*")) {
                stack.push(stack.pop() * stack.pop());
            } else if (token.equals("/")) {
                var b = stack.pop();
                var a = stack.pop();
                stack.push(a / b);
            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
    }
}
