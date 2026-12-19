// LeetCode 2685. Count the Number of Complete Components
// URL: https://leetcode.com/problems/count-the-number-of-complete-components/
// Difficulty: Medium | Language: java
// Runtime: 11 ms | Memory: 47.8 MB | Submitted: 2026-07-11

class Solution {
    void dfs(List<List<Integer>> graph,boolean visited[],int node){
        if(visited[node]) return;
        visited[node] = true;
        v++;
        d+=graph.get(node).size();
        for(int nei : graph.get(node)){
            dfs(graph,visited,nei);
        }
    }
    int v,d;
    public int countCompleteComponents(int n, int[][] edges) {
        int count = 0 ;
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0 ; i < n ; i++){
            graph.add(new ArrayList<>());
        }
        for(int arr[] : edges){
            int u = arr[0];
            int v = arr[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        boolean visited[] = new boolean[n];
        // System.out.print(graph);
        for(int i = 0 ; i < n ; i++){
            if(!visited[i]) {
                v = 0; d = 0;
                dfs(graph,visited,i);
                if(d==(v*(v-1))) count++;
            }
        }
        return count;
    }
}
