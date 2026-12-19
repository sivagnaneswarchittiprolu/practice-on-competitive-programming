// LeetCode 2161. Partition Array According to Given Pivot
// URL: https://leetcode.com/problems/partition-array-according-to-given-pivot/
// Difficulty: Medium | Language: java
// Runtime: 4 ms | Memory: 159.4 MB | Submitted: 2026-06-29

class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int n = nums.length;
        int[] ans = new int[n];

        int left = 0;
        int right = n - 1;

        int i = 0;
        int j = n - 1;

        while (i < n) {
            if (nums[i] < pivot) {
                ans[left++] = nums[i];
            }

            if (nums[j] > pivot) {
                ans[right--] = nums[j];
            }

            i++;
            j--;
        }

        // Remaining positions contain pivot
        while (left <= right) {
            ans[left++] = pivot;
        }

        return ans;
    }
}
