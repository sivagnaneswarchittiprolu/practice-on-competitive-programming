// LeetCode 3761. Minimum Absolute Distance Between Mirror Pairs
// URL: https://leetcode.com/problems/minimum-absolute-distance-between-mirror-pairs/
// Difficulty: Medium | Language: java
// Runtime: 1580 ms | Memory: 126.1 MB | Submitted: 2026-04-17

class Solution {
    public int minMirrorPairDistance(int[] nums) {
        int min = Integer.MAX_VALUE;
        Map<String,Integer> map = new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++){
            String str = String.valueOf(nums[i]);
    
            String rev = new StringBuilder(str).reverse().toString();
            for(char j : rev.toCharArray()){
                if(j=='0'){
                    rev = rev.substring(1,rev.length());
                }
                else break;
            }
            System.out.println(str+" "+rev);

            if(map.containsKey(str) && map.get(str)!=i){
                int val = map.get(str);
                min = Math.min(min,Math.abs(val-i));
            }
            map.put(rev,i);
        }
        return min==Integer.MAX_VALUE ? -1 : min;
    }
}
