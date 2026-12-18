import java.util.ArrayDeque;
import java.util.Deque;
class MinStack {
    private final Deque<Integer> stack = new ArrayDeque<>();
    private final Deque<Integer> minstack = new ArrayDeque<>();
    public MinStack() {
        
    }
    
    public void push(int value) {
        stack.push(value);
        int currentMin = 0;
        if (minstack.isEmpty()) {
            currentMin = value;
        }
        else {
            currentMin=Math.min(value,minstack.peek()); // comparing pairs: last added and about-to add elements
        }
        minstack.push(currentMin);
    }
    
    public void pop() {
        stack.pop();
        minstack.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minstack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
