// LeetCode 1207. Unique Number of Occurrences
// URL: https://leetcode.com/problems/unique-number-of-occurrences/
// Difficulty: Easy | Language: java
// Runtime: 3 ms | Memory: 43.8 MB | Submitted: 2026-01-02

class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer,Integer> map = new LinkedHashMap<>();
        List<Integer> li = new ArrayList<>();
        for(int i : arr){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        // System.out.println(map);
        for(Map.Entry<Integer,Integer> mp : map.entrySet()){
            Integer value = mp.getValue();
            if(li.contains(value)){
                return false;
            }
            li.add(value);
        }
        return true;
    }
}
