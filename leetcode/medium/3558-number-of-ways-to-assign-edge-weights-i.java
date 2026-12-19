// LeetCode 3558. Number of Ways to Assign Edge Weights I
// URL: https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/
// Difficulty: Medium | Language: java
// Runtime: 591 ms | Memory: 296.6 MB | Submitted: 2026-06-11

class Solution {
    List<List<Integer>> graph;
    int n;
    int max;
    Solution(){
        graph = new ArrayList<>();
        for(int i = 0 ; i <= 100000 ; i++){
            graph.add(new ArrayList<>());
        }
        n = 0;
    }
    public int assignEdgeWeights(int[][] edges) {
        for(int arr[]: edges){
            int u = arr[0];
            int v = arr[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
            n = Math.max(n,Math.max(u,v));
        }
        max = -1;
        int arr[] = new int[n+1];
        dfs(arr,0,1);
        long ans = 1;
        for(int i = 0 ; i < max-1 ; i++){
            ans = (ans*2)%1000000007;
        }
        return (int)ans;
    }
    void dfs(int visited[],int dist,int n){
        if(visited[n]==1) return;
        visited[n] = 1;
        max = Math.max(max,dist);
        for(int nei : graph.get(n)){
            dfs(visited,dist+1,nei);
        }
    }
}
