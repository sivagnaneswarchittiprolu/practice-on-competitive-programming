// LeetCode 851. Loud and Rich
// URL: https://leetcode.com/problems/loud-and-rich/
// Difficulty: Medium | Language: java
// Runtime: 293 ms | Memory: 57.1 MB | Submitted: 2026-06-12

class Solution {
    public int[] loudAndRich(int[][] richer, int[] queit) {
        if(queit.length<2) return queit;
        List<List<Integer>> graph = new ArrayList<>();
        int n = queit.length;
        for(int i = 0 ; i < n ; i++){
            graph.add(new ArrayList<>());
        }
        for(int arr[] : richer){
            int u = arr[0];
            int v = arr[1];
            graph.get(v).add(u);
        }
        // System.out.println(graph);
        int ans[] = new int[n];
        for(int i = 0 ; i < n ; i++){
            Queue<Integer> q = new LinkedList<>();
            q.add(i);
            int visited[] = new int[n];
            int node = i;
            int deg = queit[i];
            while(q.size()>0){
                int nn = q.remove();
                if(visited[nn]==1) continue;
                visited[nn] = 1;
                if(queit[nn]<deg){
                    deg = queit[nn];
                    node = nn;
                }
                for(int nei : graph.get(nn)){
                    q.add(nei);
                }
            }
            ans[i] = node;
        }
        return ans;
    }
}
