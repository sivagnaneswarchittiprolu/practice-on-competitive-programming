// LeetCode 210. Course Schedule II
// URL: https://leetcode.com/problems/course-schedule-ii/
// Difficulty: Medium | Language: java
// Runtime: 7 ms | Memory: 48.1 MB | Submitted: 2026-07-13

class Solution {
    public int[] findOrder(int n, int[][] pre) {
        int m = pre.length;
        List<Set<Integer>> graph = new ArrayList<>();
        for(int i = 0 ; i < n ; i++){
            graph.add(new HashSet<>());
        }
        int ind[] = new int[n];
        for(int i = 0 ; i < m ; i++){
            int u = pre[i][0];
            int v = pre[i][1];
            graph.get(v).add(u);
            ind[u]++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i = 0 ; i < n ; i++){
            if(ind[i]==0) pq.add(i);
        }
        int arr[] = new int[n];
        int j = 0;
        while(!pq.isEmpty()){
            int nn = pq.remove();
            arr[j++] = nn;
            for(int i:graph.get(nn)){
                ind[i]--;
                if(ind[i]==0)pq.add(i);
            }
        }
        return j==n?arr:new int[0];
    }
}
