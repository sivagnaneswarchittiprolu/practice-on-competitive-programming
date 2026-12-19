// LeetCode 1291. Sequential Digits
// URL: https://leetcode.com/problems/sequential-digits/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 41.9 MB | Submitted: 2026-07-13

class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        List<Integer> ans = new ArrayList<>();
        String str = "123456789";
        for(int i = 0 ; i < str.length() ; i++){
            for(int j = i+1 ; j < str.length() ; j++){
                String s = str.substring(i,j+1);
                long n = Integer.parseInt(s);
                // System.out.println(n);
                if(n>high) break;
                if(n>=low && n<=high){
                    ans.add((int)n);
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}
