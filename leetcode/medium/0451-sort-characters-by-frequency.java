// LeetCode 451. Sort Characters By Frequency
// URL: https://leetcode.com/problems/sort-characters-by-frequency/
// Difficulty: Medium | Language: java
// Runtime: 11 ms | Memory: 47.5 MB | Submitted: 2026-07-10

class Solution {
    public String frequencySort(String s) {
        Map<Character,Integer> map = new HashMap<>();
        for(char c : s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int n = s.length();
        List<Character>[] bucket = new ArrayList[n+1];
        for(Map.Entry<Character,Integer> mp : map.entrySet()){
            char key = mp.getKey();
            int v = map.get(key);
            if(bucket[v]==null) bucket[v] = new ArrayList<>();
            bucket[v].add(key);
        }
        StringBuilder sb = new StringBuilder();
        for (int pos = bucket.length - 1; pos >= 0; pos--)
            if (bucket[pos] != null)
                for (char c : bucket[pos])
                    for (int i = 0; i < pos; i++)
                        sb.append(c);

        return sb.toString();
    }
}
