// LeetCode 3848. Check Digitorial Permutation
// URL: https://leetcode.com/problems/check-digitorial-permutation/
// Difficulty: Medium | Language: java
// Runtime: 4 ms | Memory: 43.4 MB | Submitted: 2026-02-22

class Solution {
    int arr[] = new int[10];
    Solution(){
        arr[0] = 1;
        for(int i = 1 ; i < 10 ; i++){
            arr[i] = i * arr[i-1];
        }
    }
    public boolean isDigitorialPermutation(int n) {
        List<Integer> li = new ArrayList<>();
        List<Integer> li2 = new ArrayList<>();
        int max = n;
        int sum = 0 ;
        while(n>0){
            int a = n%10;
            li.add(a);
            sum+=arr[a];
            n = n / 10;
        }
        Collections.sort(li);
        while(sum>0){
            int a = sum%10;
            li2.add(a);
            sum = sum/10;
        }
        Collections.sort(li2);
        return li.equals(li2);
    }
}
