// LeetCode 54. Spiral Matrix
// URL: https://leetcode.com/problems/spiral-matrix/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 42.8 MB | Submitted: 2026-05-10

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> li = new ArrayList<>();
        int m = matrix.length;
        int n = matrix[0].length;
        for(int i = 0 ; i < (Math.min(m,n)+1)/2 ; i++){
            for(int j = i ; j < n-i ; j++){
                li.add(matrix[i][j]);
            }
            for(int j = i+1 ; j < m-i ; j++){
                li.add(matrix[j][n-i-1]);
            }
            if(m-i-1!=i)
            for(int j = n-i-2 ; j >= i ; j--){
                li.add(matrix[m-i-1][j]);
            }
            if(n-i-1 != i)
            for(int j = m-i-2 ; j >= i+1 ; j--){
                li.add(matrix[j][i]);
            }
        }
        return li;
    }
}
