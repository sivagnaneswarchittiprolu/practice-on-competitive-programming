// LeetCode 3975. Filter Occupied Intervals
// URL: https://leetcode.com/problems/filter-occupied-intervals/
// Difficulty: Medium | Language: java
// Runtime: 73 ms | Memory: 149.6 MB | Submitted: 2026-06-28

class Solution {
    public List<List<Integer>> filterOccupiedIntervals(int[][] o, int freeStart, int freeEnd) {
         if (o == null || o.length == 0) {
            return new ArrayList<>();
        }
        Arrays.sort(o, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        int[] currentInterval = o[0];

        for (int i = 1; i < o.length; i++) {
            int[] nextInterval = o[i];
            if (nextInterval[0] <= currentInterval[1] + 1) {
                currentInterval[1] = Math.max(currentInterval[1], nextInterval[2 - 1]);
            } else {
                merged.add(currentInterval);
                currentInterval = nextInterval;
            }
        }
        merged.add(currentInterval);

        List<List<Integer>> result = new ArrayList<>();

        for (int[] interval : merged) {
            int start = interval[0];
            int end = interval[1];

            if (end < freeStart || start > freeEnd) {
                result.add(Arrays.asList(start, end));
            } else {
                if (start < freeStart) {
                    result.add(Arrays.asList(start, freeStart - 1));
                }
                if (end > freeEnd) {
                    result.add(Arrays.asList(freeEnd + 1, end));
                }
            }
        }

        return result;
    }
}
