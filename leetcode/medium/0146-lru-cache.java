// LeetCode 146. LRU Cache
// URL: https://leetcode.com/problems/lru-cache/
// Difficulty: Medium | Language: java
// Runtime: 45 ms | Memory: 130.6 MB | Submitted: 2026-03-03

class LRUCache {
    Map<Integer,Integer> map;
    int k;
    public LRUCache(int capacity) {
        map = new LinkedHashMap<>(capacity, 0.75f, true);
        k = capacity;
    }
    
    public int get(int key) {
        return map.getOrDefault(key,-1);
    }
    
    public void put(int key, int value) {
        map.put(key,value);
        if (map.size() > k) {
            Integer lruKey = map.keySet().iterator().next();
            map.remove(lruKey);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
