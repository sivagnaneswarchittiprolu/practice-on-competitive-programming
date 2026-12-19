// LeetCode 3898. Find the Degree of Each Vertex
// URL: https://leetcode.com/problems/find-the-degree-of-each-vertex/
// Difficulty: Easy | Language: java
// Runtime: 3 ms | Memory: 48.4 MB | Submitted: 2026-04-12

class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n = matrix.length;
        int arr[] = new int[n];
        for(int i = 0 ; i < n ; i++){
            int count=0;
            for(int j = 0 ; j < n ; j++){
                if(matrix[i][j]==1) count++;
            }
            arr[i] = count;
        }
        return arr;
    }
}
