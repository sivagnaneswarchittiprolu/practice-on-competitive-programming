// LeetCode 9. Palindrome Number
// URL: https://leetcode.com/problems/palindrome-number/
// Difficulty: Easy | Language: c
// Runtime: 8 ms | Memory: 5.6 MB | Submitted: 2024-04-23

bool isPalindrome(long long int x) {
 long long int i,a=0,b;
  b=x;
  while(x>0){
    i=x%10;
    a=a * 10+i;
    x=x/10;
  }
    if(a==b){
        return 1;
    }
    else {
        return 0;
    }
}
