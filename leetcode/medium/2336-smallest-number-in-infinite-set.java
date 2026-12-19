// LeetCode 2336. Smallest Number in Infinite Set
// URL: https://leetcode.com/problems/smallest-number-in-infinite-set/
// Difficulty: Medium | Language: java
// Runtime: 75 ms | Memory: 47.2 MB | Submitted: 2026-01-30

class SmallestInfiniteSet {
    Set<Integer> set = new HashSet<>();
    PriorityQueue<Integer> pq = new PriorityQueue<>();

    public SmallestInfiniteSet(){
        for(int i = 1 ; i <= 1000; i++){
            set.add(i);
            pq.add(i);
        }
    }
    
    public int popSmallest() {
        int n = pq.remove();
        set.remove(n);
        return n;
    }
    
    public void addBack(int num) {
        if(!pq.contains(num)) pq.add(num);
        set.add(num);
    }
}

/**
 * Your SmallestInfiniteSet object will be instantiated and called as such:
 * SmallestInfiniteSet obj = new SmallestInfiniteSet();
 * int param_1 = obj.popSmallest();
 * obj.addBack(num);
 */
