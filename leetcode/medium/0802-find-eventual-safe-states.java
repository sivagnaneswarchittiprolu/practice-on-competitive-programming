// LeetCode 802. Find Eventual Safe States
// URL: https://leetcode.com/problems/find-eventual-safe-states/
// Difficulty: Medium | Language: java
// Runtime: 41 ms | Memory: 80.2 MB | Submitted: 2026-06-07

class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int indegree[] = new int[n];
        List<Integer> ans = new ArrayList<>();
        List<Set<Integer>> grh = new ArrayList<>();
        for(int i = 0 ; i < n ; i++){
            grh.add(new HashSet<>());
        }
        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < graph[i].length ; j++){
                int u = i;
                int v = graph[i][j];
                grh.get(v).add(i);
                indegree[i]++;
            }
        }
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            ans.add(node);

            for (int neighbor : grh.get(node)) {
                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }
        // System.out.println(grh);
        Collections.sort(ans);
        return ans;
    }
}
