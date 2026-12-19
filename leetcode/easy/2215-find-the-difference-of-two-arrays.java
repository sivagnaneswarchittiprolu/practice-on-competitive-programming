// LeetCode 2215. Find the Difference of Two Arrays
// URL: https://leetcode.com/problems/find-the-difference-of-two-arrays/
// Difficulty: Easy | Language: java
// Runtime: 10 ms | Memory: 47.9 MB | Submitted: 2026-01-30

class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        List<List<Integer>> li = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        for(int i : nums1) set1.add(i);
        for(int i : nums2) set2.add(i);

        for(int i:set1){
            if(set2.contains(i)){
                list.add(i);
            }
        }

        for(int i:list){
            set1.remove(i);
            set2.remove(i);
        }

        li.add(new ArrayList<>(set1));
        li.add(new ArrayList<>(set2));
        return li;
    }
}
