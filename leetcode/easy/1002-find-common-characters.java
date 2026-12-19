// LeetCode 1002. Find Common Characters
// URL: https://leetcode.com/problems/find-common-characters/
// Difficulty: Easy | Language: java
// Runtime: 17 ms | Memory: 47.1 MB | Submitted: 2025-12-23

class Solution {
    public List<String> commonChars(String[] words) {
    List<String> li = new ArrayList<>();
    Map<Character,Integer> map = new HashMap<>();
    for(char i : words[0].toCharArray()){
        map.put(i,map.getOrDefault(i,0)+1);
    }
    for(int i = 1 ; i < words.length ; i++){
        Map<Character,Integer> map1 = new HashMap<>();
        for(char j: words[i].toCharArray()){
            map1.put(j,map1.getOrDefault(j,0)+1);
        }
        for(Map.Entry<Character,Integer> mp : map.entrySet()){
            char k = mp.getKey();
            int v = mp.getValue();
            int v1 = map1.getOrDefault(k,0);
            map.put(k,Math.min(v,v1));
        }
    }
    for(Map.Entry<Character,Integer> mp : map.entrySet()){
        char k = mp.getKey();
        int v = mp.getValue();
        for(int i = 0 ; i < v ; i++){
            li.add(String.valueOf(k));
        }
    }
    return li;
    }
}
