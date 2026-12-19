// LeetCode 347. Top K Frequent Elements
// URL: https://leetcode.com/problems/top-k-frequent-elements/
// Difficulty: Medium | Language: java
// Runtime: 11 ms | Memory: 47.7 MB | Submitted: 2026-06-21

class Solution {

    public int[] topKFrequent(int[] nums, int k) {

        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        List<Integer>[] bucket = new ArrayList[n + 1];
        for (int key : map.keySet()) {

            int freq = map.get(key);
            if (bucket[freq] == null) {
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(key);
        }

        int[] ans = new int[k];
        int index = 0;
        for (int i = bucket.length - 1; i >= 0 && index < k; i--) {
            if (bucket[i] != null) {
                for (int num : bucket[i]) {
                    ans[index++] = num;
                    if (index == k)
                        break;
                }
            }
        }

        return ans;
    }
}
