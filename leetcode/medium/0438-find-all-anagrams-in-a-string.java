// LeetCode 438. Find All Anagrams in a String
// URL: https://leetcode.com/problems/find-all-anagrams-in-a-string/
// Difficulty: Medium | Language: java
// Runtime: 67 ms | Memory: 48.5 MB | Submitted: 2026-07-11

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int n = s.length();
        int k = p.length();
        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();
        List<Integer> li = new ArrayList<>();
        if(n<k) return li;
        for(char c : p.toCharArray()){
            map1.put(c,map1.getOrDefault(c,0)+1);
        }
        for(int i = 0 ; i < k ; i++){
            map2.put(s.charAt(i),map2.getOrDefault(s.charAt(i),0)+1);
        }
        if(map1.equals(map2)) li.add(0);
        for(int i = k ; i < n ; i++){
            map2.put(s.charAt(i),map2.getOrDefault(s.charAt(i),0)+1);
            map2.put(s.charAt(i-k),map2.getOrDefault(s.charAt(i-k),0)-1);
            if(map2.get(s.charAt(i-k))==0) map2.remove(s.charAt(i-k));
            if(map1.equals(map2)) li.add(i-k+1);
        }
        return li;
    }
}
