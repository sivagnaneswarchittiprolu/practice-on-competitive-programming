// LeetCode 3867. Sum of GCD of Formed Pairs
// URL: https://leetcode.com/problems/sum-of-gcd-of-formed-pairs/
// Difficulty: Medium | Language: java
// Runtime: 59 ms | Memory: 122.5 MB | Submitted: 2026-07-16

class Solution {
    private int gcd(int a,int b){
        if(b==0) return a;
        return gcd(b,a%b);
    }
    public long gcdSum(int[] nums) {
        int max = nums[0];
        for(int i = 0 ; i < nums.length ; i++){
            max = Math.max(nums[i],max);
            nums[i] = gcd(nums[i],max);
        }
        int a = 0 ;
        int b = nums.length-1;
        Arrays.sort(nums);
        long sum = 0 ;
        while(a<b){
            sum+=gcd(nums[a],nums[b]);
            a++;
            b--;
        }
        return sum;
    }
}
