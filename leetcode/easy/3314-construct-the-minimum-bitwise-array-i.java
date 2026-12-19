// LeetCode 3314. Construct the Minimum Bitwise Array I
// URL: https://leetcode.com/problems/construct-the-minimum-bitwise-array-i/
// Difficulty: Easy | Language: java
// Runtime: 29 ms | Memory: 46.9 MB | Submitted: 2026-01-20

class Solution {
    public int[] minBitwiseArray(List<Integer> nums) {
        int ans[] = new int[nums.size()];
        for(int i = 0 ; i < nums.size() ; i++){
            int a = -1;
            for(int j = 0 ; j < nums.get(i) ; j++){
                if((j|(j+1))==nums.get(i)){
                    a = j;
                    break;
                }
            }
            ans[i] = a;
        }
        return ans;
    }
}
