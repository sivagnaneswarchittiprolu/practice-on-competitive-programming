// LeetCode 3955. Valid Binary Strings With Cost Limit
// URL: https://leetcode.com/problems/valid-binary-strings-with-cost-limit/
// Difficulty: Medium | Language: java
// Runtime: 7 ms | Memory: 47.6 MB | Submitted: 2026-06-07

class Solution {
    public List<String> generateValidStrings(int n, int k) {
        List<String> ans = new ArrayList<>();
        backtrack(0, n, k, 0, false, new StringBuilder(), ans);
        return ans;
    }
    private void backtrack(int idx, int n, int k, int cost,boolean prevOne,StringBuilder sb,
                           List<String> ans) {
        if (cost > k) return;

        if (idx == n) {
            ans.add(sb.toString());
            return;
        }

        sb.append('0');
        backtrack(idx + 1, n, k, cost, false, sb, ans);
        sb.deleteCharAt(sb.length() - 1);

        if (!prevOne) {
            sb.append('1');
            backtrack(idx + 1, n, k, cost + idx, true, sb, ans);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
