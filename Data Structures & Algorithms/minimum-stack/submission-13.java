class MinStack {
    Stack<Integer> stack;
    int min;
    public MinStack() {
        stack = new Stack<>();
        min = -1;
    }
    
    public void push(int val) {
        if(stack.isEmpty()) {
            stack.push(0);
            min = val;
        } else {
            stack.push(val - min);
            min = val < min ? val : min;
        }
    }
    
    public void pop() {
        if(stack.isEmpty()) return;
        int pop = stack.pop();
        if(pop < 0) min = min - pop;
    }
    
    public int top() {
        if(stack.peek() < 0) {
            return min;
        } else {
            return min + stack.peek();
        }
    }
    
    public int getMin() {
        return min;
    }
}
