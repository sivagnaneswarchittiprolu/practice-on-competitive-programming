// LeetCode 3741. Minimum Distance Between Three Equal Elements II
// URL: https://leetcode.com/problems/minimum-distance-between-three-equal-elements-ii/
// Difficulty: Medium | Language: java
// Runtime: 117 ms | Memory: 274.7 MB | Submitted: 2026-04-11

class Solution {
    public int minimumDistance(int[] arr) {
        Map<Integer,List<Integer>> map = new HashMap<>();
        for(int i = 0 ; i < arr.length ; i++){
            if(!map.containsKey(arr[i])){
                map.put(arr[i],new ArrayList<>());
            }
            map.get(arr[i]).add(i);
        }
        int min = Integer.MAX_VALUE;
        for(Map.Entry<Integer,List<Integer>> mp : map.entrySet()){
            List<Integer> li = mp.getValue();
            if(li.size()>=3){
                for(int i = 0 ; i+2 < li.size() ; i++){
                    int dist = 2*(li.get(i+2)-li.get(i));
                    min = Math.min(min,dist);
                }
            }
        }
        return min==Integer.MAX_VALUE ? -1 : min;
    }
}
