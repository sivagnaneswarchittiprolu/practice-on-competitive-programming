// LeetCode 74. Search a 2D Matrix
// URL: https://leetcode.com/problems/search-a-2d-matrix/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 44.2 MB | Submitted: 2026-07-10

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for(int i=0;i<matrix.length;i++)
        {
            if(target>matrix[i][matrix[0].length-1])
            {
                continue;
            }
            else
            {
                int low = 0;
                int high =matrix[i].length-1;
                while(low<=high)
                {
                    int mid = (low+high)/2;
                    if(target==matrix[i][mid])
                    {
                        return true;
                    }
                    else if(target>matrix[i][mid])
                    {
                        low = mid+1;
                    }
                    else
                    {
                        high = mid-1;
                    }
                }
            }
        }
         return false;
    } 
}
