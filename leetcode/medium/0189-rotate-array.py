# LeetCode 189. Rotate Array
# URL: https://leetcode.com/problems/rotate-array/
# Difficulty: Medium | Language: python
# Runtime: 0 ms | Memory: 22.5 MB | Submitted: 2025-06-25

class Solution(object):
    def rotate(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: None Do not return anything, modify nums in-place instead.
        """
        n = len(nums)
        k = k % n
        nums[:] = nums[n-k:]+nums[:n-k]
