// LeetCode 1431. Kids With the Greatest Number of Candies
// URL: https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 44.2 MB | Submitted: 2026-01-30

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extra) {
        List<Boolean> li = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        for(int i:candies){
            max = Math.max(i,max);
        }
        for(int i:candies){
            if(i+extra>=max) li.add(true);
            else li.add(false);
        }
        return li;
    }
}
