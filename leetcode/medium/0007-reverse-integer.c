// LeetCode 7. Reverse Integer
// URL: https://leetcode.com/problems/reverse-integer/
// Difficulty: Medium | Language: c
// Runtime: 0 ms | Memory: 5.3 MB | Submitted: 2024-04-24

int reverse(long long int x){
    long long int sum=0;
    while(x){
        sum=sum*10+x%10;
        x=x/10;
    }
   if(sum>INT_MAX || sum<INT_MIN) return 0;
        return sum;
}
