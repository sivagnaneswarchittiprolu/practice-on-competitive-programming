// LeetCode 1415. The k-th Lexicographical String of All Happy Strings of Length n
// URL: https://leetcode.com/problems/the-k-th-lexicographical-string-of-all-happy-strings-of-length-n/
// Difficulty: Medium | Language: java
// Runtime: 33 ms | Memory: 48.1 MB | Submitted: 2026-03-14

class Solution {
    void dfs(String str,int i,int n,List<String> li){
        if(n==i){
            li.add(str);
            return;
        }
        char ch = str.charAt(str.length()-1);
        if(ch=='a'){
            dfs(str+"b",i+1,n,li);
            dfs(str+"c",i+1,n,li);
        }
        else if(ch=='b'){
            dfs(str+"a",i+1,n,li);
            dfs(str+"c",i+1,n,li);
        }
        else{
            dfs(str+"a",i+1,n,li);
            dfs(str+"b",i+1,n,li);
        }
    }
    public String getHappyString(int n, int k) {
        List<String> li = new ArrayList<>();
        dfs("a",1,n,li);
        dfs("c",1,n,li);
        dfs("b",1,n,li);
        Collections.sort(li,(x,y)->(x+y).compareTo(y+x));
        // System.out.println(li);
        if(li.size()<k) return "";
        return li.get(k-1);
    }
}
