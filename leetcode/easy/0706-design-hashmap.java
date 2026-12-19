// LeetCode 706. Design HashMap
// URL: https://leetcode.com/problems/design-hashmap/
// Difficulty: Easy | Language: java
// Runtime: 18 ms | Memory: 51.7 MB | Submitted: 2026-07-08

class MyHashMap {
    Map<Integer,Integer> map;
    public MyHashMap() {
        map = new HashMap<>();
    }
    
    public void put(int key, int value) {
        map.put(key,value);
    }
    
    public int get(int key) {
        return map.get(key)==null ? -1 : map.get(key);
    }
    
    public void remove(int key) {
        map.remove(key);
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */
