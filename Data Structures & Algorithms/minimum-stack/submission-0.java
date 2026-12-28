class MinStack {
    private record Entry(int val, int min) {};
    private final Deque<Entry> stack;

    public MinStack() {
        this.stack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        Entry current = stack.peek();
        var min = current != null ? Math.min(current.min, val) : val;
        Entry entry = new Entry(val, min);
        stack.push(entry);
    }
    
    public void pop() {
        stack.poll();
    }
    
    public int top() {
        return stack.peek().val;
    }
    
    public int getMin() {
        return stack.peek().min;
    }
}
