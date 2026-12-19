// LeetCode 232. Implement Queue using Stacks
// URL: https://leetcode.com/problems/implement-queue-using-stacks/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 42.7 MB | Submitted: 2026-02-12

class MyQueue {
    Stack<Integer> first;
    Stack<Integer> second;
    public MyQueue() {
        first = new Stack<>();
        second = new Stack<>();
    }
    
    public void push(int x) {
        first.add(x);
    }
    
    public int pop() {
        while(!first.isEmpty()){
            second.add(first.pop());
        }
        int popped = second.pop();
        while(!second.isEmpty()){
            first.add(second.pop());
        }
        return popped;
    }
    
    public int peek() {
        while(!first.isEmpty()){
            second.add(first.pop());
        }
        int popped = second.peek();
        while(!second.isEmpty()){
            first.add(second.pop());
        }
        return popped;
    }
    public boolean empty() {
        return first.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */
