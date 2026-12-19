// LeetCode 2301. Match Substring After Replacement
// URL: https://leetcode.com/problems/match-substring-after-replacement/
// Difficulty: Hard | Language: java
// Runtime: 2384 ms | Memory: 46.1 MB | Submitted: 2026-12-09

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = sub.length();
        Map<Character,Set<Character>> map = new HashMap<>();
        for (char[] ch : mappings) {
            map.computeIfAbsent(ch[0], k -> new HashSet<>())
               .add(ch[1]);

        }
        for(int i = 0 ; i < s.length()-n+1 ; i++){
            char arr[] = s.substring(i,i+n).toCharArray();
            int same = 0;
            for(int j = 0 ; j < n ; j++){
                if(arr[j]==sub.charAt(j)) same++;
                if(map.containsKey(sub.charAt(j))){
                    Set ans = map.get(sub.charAt(j));
                    if(ans.contains(arr[j])) same++;
                }
            }
            if(same==n) return true;
        }
        return false;
    }
}
