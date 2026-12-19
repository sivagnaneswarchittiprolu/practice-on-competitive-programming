// LeetCode 1103. Distribute Candies to People
// URL: https://leetcode.com/problems/distribute-candies-to-people/
// Difficulty: Easy | Language: java
// Runtime: 2 ms | Memory: 42.7 MB | Submitted: 2026-05-22

class Solution {
    public int[] distributeCandies(int candies, int n) {
        int arr[] = new int[n];
        int ti = 1; 
        while(candies>0){
            for(int i = 0 ; i < n ; i++){
                if(candies>0){
                    if(candies<ti){
                        arr[i] += candies;
                        candies = 0;
                        break;
                    }
                    arr[i]+=ti;
                    candies-=ti;
                    ti++;
                }
                else{
                    break;
                }
            }
        }
        return arr;
    }
}
