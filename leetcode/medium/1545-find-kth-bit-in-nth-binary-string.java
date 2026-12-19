// LeetCode 1545. Find Kth Bit in Nth Binary String
// URL: https://leetcode.com/problems/find-kth-bit-in-nth-binary-string/
// Difficulty: Medium | Language: java
// Runtime: 173 ms | Memory: 51.3 MB | Submitted: 2026-03-03

class Solution {
    public char findKthBit(int n, int k) {
        String str = "0";

        while(n--!=1){
            int l = str.length();
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("1");
            for(int i = l - 1 ; i>= 0 ;i--){
                char ch = str.charAt(i);
                if(ch=='0') sb.append("1");
                else sb.append("0");
            }
            str=sb.toString();
        }
        System.out.println(str);
        return str.charAt(k-1);
    }
}
