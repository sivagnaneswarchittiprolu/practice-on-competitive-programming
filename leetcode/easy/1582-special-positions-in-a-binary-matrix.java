// LeetCode 1582. Special Positions in a Binary Matrix
// URL: https://leetcode.com/problems/special-positions-in-a-binary-matrix/
// Difficulty: Easy | Language: java
// Runtime: 10 ms | Memory: 47.6 MB | Submitted: 2026-03-04

class Solution {
    public int numSpecial(int[][] mat) {
        int r = mat.length;
        int c = mat[0].length;
        int cnt = 0 ;
        List<Integer> row = new ArrayList<>();
        List<Integer> col = new ArrayList<>();
        for(int i = 0 ; i < r ; i++){
            int count = 0 ;
            for(int j = 0 ; j < c ; j++){
                if(mat[i][j]==1) count++;
            }
            row.add(count);
        }
        for(int i = 0 ; i < c ; i++){
            int count = 0 ;
            for(int j = 0 ; j < r ; j++){
                if(mat[j][i]==1) count++;
            }
            col.add(count);
        }
        System.out.print(row + " " + col); 
        for(int i = 0 ; i < r ; i++){
            for(int j = 0 ; j < c ; j++){
                if(row.get(i)==1 && col.get(j)==1 && mat[i][j]==1) cnt++;
            }
        }
        // System.out.print(row+" "+col);
        return cnt;
    }
}
