// LeetCode 48. Rotate Image
// URL: https://leetcode.com/problems/rotate-image/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 43.3 MB | Submitted: 2026-05-09

class Solution {
    public void rotate(int[][] matrix) {
        int r = matrix.length;
        for(int i = 0 ; i < r ; i++){
            for(int j = i ; j < r ; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for(int i = 0 ; i < r ; i++){
            int j = 0 , n = r-1;
            while(j<=n){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][n];
                matrix[i][n] = temp;
                j++;
                n--;
            }
        }

    }
}
