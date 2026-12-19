// LeetCode 207. Course Schedule
// URL: https://leetcode.com/problems/course-schedule/
// Difficulty: Medium | Language: java
// Runtime: 15 ms | Memory: 47.8 MB | Submitted: 2026-06-07

class Solution {
    public boolean canFinish(int n, int[][] pre) {
        List<Set<Integer>> graph = new ArrayList<>();
        int m = pre.length;
        for(int i = 0 ; i < n ; i++){
            graph.add(new HashSet<>());
        }
        int ind[] = new int[n];
        for(int arr[]:pre){
            int u = arr[0];
            int v = arr[1];
            graph.get(v).add(u);
            ind[u]++;
        }
        int count = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i = 0 ; i < n ; i++){
            if(ind[i]==0){
                pq.add(i);
            }
        }
        System.out.println(graph);
        while(!pq.isEmpty()){
            int nn = pq.remove();
            count++;
            for(int i:graph.get(nn)){
                ind[i]--;
                if(ind[i]==0)pq.add(i);
            }
        }
        return count==n;
    }
}
