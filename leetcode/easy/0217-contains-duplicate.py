# LeetCode 217. Contains Duplicate
# URL: https://leetcode.com/problems/contains-duplicate/
# Difficulty: Easy | Language: python
# Runtime: 7 ms | Memory: 26.1 MB | Submitted: 2025-06-09

class Solution(object):
    def containsDuplicate(self, nums):
        """
        :type nums: List[int]
        :rtype: bool
        """

        return len(nums) != len(set(nums))
