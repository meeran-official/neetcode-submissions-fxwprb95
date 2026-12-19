class MinStack {
    Stack<Long> stack;
    long min;
    public MinStack() {
        stack = new Stack<>();
        min = -1;
    }
    
    public void push(int val) {
        if(stack.isEmpty()) {
            stack.push(0L);
            min = val;
        } else {
            stack.push(val - min);
            min = val < min ? val : min;
        }
    }
    
    public void pop() {
        if(stack.isEmpty()) return;
        long pop = stack.pop();
        if(pop < 0) min = min - pop;
    }
    
    public int top() {
        if(stack.peek() < 0) {
            return (int) min;
        } else {
            return (int) (min + stack.peek());
        }
    }
    
    public int getMin() {
        return (int) min;
    }
}
