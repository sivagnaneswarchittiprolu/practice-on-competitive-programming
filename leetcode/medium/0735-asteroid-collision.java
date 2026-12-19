// LeetCode 735. Asteroid Collision
// URL: https://leetcode.com/problems/asteroid-collision/
// Difficulty: Medium | Language: java
// Runtime: 5 ms | Memory: 47.4 MB | Submitted: 2026-03-12

class Solution {
    public int[] asteroidCollision(int[] A) {
        Stack<Integer> st = new Stack<>();
        for (int i : A) {
            if (i > 0) {
                st.add(i);
                continue;
            }
            while (!st.isEmpty() && st.peek() > 0 && st.peek() < -i) {
                st.pop(); 
            }
            if (st.isEmpty() || st.peek() < 0) {
                st.add(i);
            }
            else if (st.peek() == -i) {
                st.pop();
            }
        }
        
        int n = st.size();
        int ans[] = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            ans[i] = st.pop();
        }
        return ans;
    }
}
