# LeetCode 704. Binary Search
# URL: https://leetcode.com/problems/binary-search/
# Difficulty: Easy | Language: python
# Runtime: 0 ms | Memory: 13.4 MB | Submitted: 2025-07-08

class Solution(object):
    def search(self, nums, target):
        """
        :type nums: List[int]
        :type target: int
        :rtype: int
        """
        for i in range(len(nums)) :
            if nums[i]==target :
                return i
        return -1
