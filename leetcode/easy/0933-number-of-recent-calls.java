// LeetCode 933. Number of Recent Calls
// URL: https://leetcode.com/problems/number-of-recent-calls/
// Difficulty: Easy | Language: java
// Runtime: 22 ms | Memory: 59.7 MB | Submitted: 2026-02-10

class RecentCounter {
    Queue<Integer> q ;
    public RecentCounter() {
        q = new LinkedList<>();
    }
    
    public int ping(int t) {
        q.add(t);
        while(!q.isEmpty() && q.peek()<t-3000) q.poll();
        return q.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */
