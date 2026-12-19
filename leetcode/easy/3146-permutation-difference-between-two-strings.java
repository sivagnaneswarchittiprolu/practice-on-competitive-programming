// LeetCode 3146. Permutation Difference between Two Strings
// URL: https://leetcode.com/problems/permutation-difference-between-two-strings/
// Difficulty: Easy | Language: java
// Runtime: 4 ms | Memory: 45.2 MB | Submitted: 2025-12-22

class Solution {
    public int findPermutationDifference(String s, String t) {
        Map<Character,Integer> map1 = new LinkedHashMap<>();
        Map<Character,Integer> map2 = new LinkedHashMap<>();
        int j =0;
        for(char i : s.toCharArray()){
            map1.put(i,j);
            j++;
        }
        j =0;
        for(char i : t.toCharArray()){
            map2.put(i,j);
            j++;
        }
        int sum = 0;
        for(Map.Entry<Character,Integer> mp : map1.entrySet()){
            Character c = mp.getKey();
            Integer v = mp.getValue();
            Integer v1 = map2.get(c);
            sum += Math.abs(v-v1);
        }
        return sum;
    }
}
