// LeetCode 1189. Maximum Number of Balloons
// URL: https://leetcode.com/problems/maximum-number-of-balloons/
// Difficulty: Easy | Language: java
// Runtime: 2 ms | Memory: 43.3 MB | Submitted: 2026-06-22

class Solution {
    public int maxNumberOfBalloons(String text) {
        int arr[] = new int[26];
        Arrays.fill(arr,-1);
        String str = "balloon";
        for(char i : str.toCharArray()){
            int j = i-'a';
            if(arr[j]==-1)arr[j]=0;
        }
        for(char i : text.toCharArray()){
            int j = i-'a';
            if(arr[j]!=-1)arr[j]++;
        }
        // for(int j : arr) System.out.println(j);
        int min = Integer.MAX_VALUE;
        for(int i = 0 ; i < 26 ; i++){
            if(arr[i]!=-1){
                int value = arr[i];
                if(i==11 || i==14) value/=2;
                min = Math.min(value,min);
            }
        }
        return min;
    }
}
