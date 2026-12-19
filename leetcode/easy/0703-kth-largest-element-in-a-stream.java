// LeetCode 703. Kth Largest Element in a Stream
// URL: https://leetcode.com/problems/kth-largest-element-in-a-stream/
// Difficulty: Easy | Language: java
// Runtime: 2748 ms | Memory: 57.5 MB | Submitted: 2026-07-12

class KthLargest {
    List<Integer> li = new ArrayList<>();
    int k;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        for(int i:nums){
            li.add(i);
        }
    }
    
    public int add(int val) {
        li.add(val);
        Collections.sort(li);
        return li.get(li.size()-k);
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */
