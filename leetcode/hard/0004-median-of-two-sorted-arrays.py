# LeetCode 4. Median of Two Sorted Arrays
# URL: https://leetcode.com/problems/median-of-two-sorted-arrays/
# Difficulty: Hard | Language: python
# Runtime: 1 ms | Memory: 12.6 MB | Submitted: 2025-06-08

class Solution(object):
    def findMedianSortedArrays(self, nums1, nums2):
        """
        :type nums1: List[int]
        :type nums2: List[int]
        :rtype: float
        """
        nums3 = nums1 + nums2
        nums3.sort()
        mid = len(nums3)//2
        if len(nums3)%2==0:
            return (nums3[mid]+nums3[mid-1])/2.0
        else :
            return nums3[mid]
