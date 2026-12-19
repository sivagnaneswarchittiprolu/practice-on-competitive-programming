// LeetCode 1356. Sort Integers by The Number of 1 Bits
// URL: https://leetcode.com/problems/sort-integers-by-the-number-of-1-bits/
// Difficulty: Easy | Language: java
// Runtime: 10 ms | Memory: 47.1 MB | Submitted: 2026-02-25

class Solution {
    public int[] sortByBits(int[] arr) {
        int n = arr.length;
        TreeMap<Integer,List<Integer>> map = new TreeMap<>();
        for(int i : arr){
            int count = 0 ;
            for(int j = 0 ; j < 31 ; j++){
                if((i & (1<<j))!=0) count++;
            }
            if(map.containsKey(count)) map.get(count).add(i);
            else{
                map.put(count,new ArrayList<>());
                map.get(count).add(i);
            }
        } 
        // System.out.print(map);
        int s = 0 ;
        for(Map.Entry<Integer,List<Integer>> mp : map.entrySet()){
            List<Integer> li = mp.getValue();
            Collections.sort(li);
            for(int i : li) arr[s++]=i;
        }
        return arr;
    }
}
