// LeetCode 1009. Complement of Base 10 Integer
// URL: https://leetcode.com/problems/complement-of-base-10-integer/
// Difficulty: Easy | Language: java
// Runtime: 6 ms | Memory: 42.1 MB | Submitted: 2026-03-11

class Solution {
    public int bitwiseComplement(int n) {
        if(n==0) return 1;
        int ans = 0 ;
        int i = 0 ;
        while(n>0){
            int bit = n%2;
            n = n/2;
            if(bit==0) ans = (ans|(1<<i));
            i++;
            System.out.println(bit);
        }
        System.out.print(Integer.toBinaryString(ans));
        return ans;
    }
}
