// LeetCode 2492. Minimum Score of a Path Between Two Cities
// URL: https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/
// Difficulty: Medium | Language: java
// Runtime: 8 ms | Memory: 127.7 MB | Submitted: 2026-07-04

class Solution {
    int find(int[] root, int i) {
        if (root[i] == i)
            return i;
        return root[i] = find(root, root[i]);
    }

    public int minScore(int n, int[][] roads) {
        int[] root = new int[n + 1];
        for (int i = 0; i <= n; i++)
            root[i] = i;

        for (int[] r : roads)
            root[find(root, r[0])] = find(root, r[1]);

        int res = 10001;
        for (int[] r : roads)
            if (find(root, r[0]) == find(root, 1))
                res = Math.min(res, r[2]);

        return res;
    }
}
