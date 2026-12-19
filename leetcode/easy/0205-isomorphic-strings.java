// LeetCode 205. Isomorphic Strings
// URL: https://leetcode.com/problems/isomorphic-strings/
// Difficulty: Easy | Language: java
// Runtime: 66 ms | Memory: 47 MB | Submitted: 2026-05-17

class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character,List<Integer>> map = new HashMap<>();
        Map<Character,List<Integer>> map1 = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(!map.containsKey(ch)){
                map.put(ch,new ArrayList<>());
            }
            map.get(ch).add(i);
        }
        for(int i = 0 ; i < s.length() ; i++){
            char ch = t.charAt(i);
            if(!map1.containsKey(ch)){
                map1.put(ch,new ArrayList<>());
            }
            map1.get(ch).add(i);
        }
        // System.out.println(map+" "+map1);
        for(int i = 0 ; i < s.length() ; i++){
            List<Integer> li = map.get(s.charAt(i));
            List<Integer> list = map1.get(t.charAt(i));
            // System.out.println(li);
            // System.out.println(list);
            if(!li.equals(list)) return false;
        }
        return true;
    }
}
