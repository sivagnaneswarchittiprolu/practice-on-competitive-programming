// LeetCode 841. Keys and Rooms
// URL: https://leetcode.com/problems/keys-and-rooms/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 46.3 MB | Submitted: 2026-03-02

class Solution {
    void dfs(List<List<Integer>> rooms,int level,int arr[]){
        if(arr[level]==1) return;
        arr[level] = 1 ;
        for(int i : rooms.get(level)){
            dfs(rooms,i,arr);
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int arr[] = new int[rooms.size()];
        Arrays.fill(arr,0);
        dfs(rooms,0,arr);
        for(int i : arr){
            if(i==0) return false;
        }
        return true;
    }
}
