# LeetCode 35. Search Insert Position
# URL: https://leetcode.com/problems/search-insert-position/
# Difficulty: Easy | Language: python
# Runtime: 2 ms | Memory: 12.9 MB | Submitted: 2025-06-07

class Solution(object):
    def searchInsert(self, nums, target):
        """
        :type nums: List[int]
        :type target: int
        :rtype: int
        """
        for i in range(len(nums)):
            if nums[i]==target :
                return i
        a = 0
        for i in range(len(nums)):
            if nums[i] < target :
                a +=1
        return a
