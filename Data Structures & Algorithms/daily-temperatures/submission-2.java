class Solution {
    private record Entry(int val, int index) {};

    public int[] dailyTemperatures(int[] temperatures) {
        final var stack = new ArrayDeque<Entry>();
        final var result = new int[temperatures.length];
        
        for (int i = 0; i < temperatures.length; i++) {
            int temp = temperatures[i];

            while (!stack.isEmpty() && temp > stack.peek().val) {
                var top = stack.pop();
                result[top.index] = i - top.index;
            }

            stack.push(new Entry(temperatures[i], i));
        }

        return result;
    }
}
