# LeetCode 852. Peak Index in a Mountain Array
# URL: https://leetcode.com/problems/peak-index-in-a-mountain-array/
# Difficulty: Medium | Language: python
# Runtime: 15 ms | Memory: 21.4 MB | Submitted: 2025-08-23

class Solution(object):
    def peakIndexInMountainArray(self, arr):
        """
        :type arr: List[int]
        :rtype: int
        """
        for i in range(len(arr)-1):
            if arr[i] > arr[i+1] :
                return i
