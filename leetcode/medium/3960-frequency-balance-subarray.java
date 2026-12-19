// LeetCode 3960. Frequency Balance Subarray
// URL: https://leetcode.com/problems/frequency-balance-subarray/
// Difficulty: Medium | Language: java
// Runtime: 496 ms | Memory: 47.4 MB | Submitted: 2026-06-14

class Solution {
    public int getLength(int[] nums) {
       int ans = 1;
        int n= nums.length;
            for (int i = 0; i < n; i++) {
            Map<Integer, Integer> freq = new HashMap<>();
            TreeMap<Integer, Integer> freqcount = new TreeMap<>();
        
            for (int j = i; j < n; j++) {
                int x = nums[j];
        
                int old = freq.getOrDefault(x, 0);
        
                if (old > 0) {
                    freqcount.put(old, freqcount.get(old) - 1);
        
                    if (freqcount.get(old) == 0) {
                        freqcount.remove(old);
                    }
                }
        
                freq.put(x, old + 1);
                int new1 = old + 1;
        
                freqcount.put(new1, freqcount.getOrDefault(new1, 0) + 1);
        
                int len = j - i + 1;
        
                if (freq.size() == 1) {
                    ans = Math.max(ans, len);
                } 
                else if (freqcount.size() == 2) {
                    int small = freqcount.firstKey();
                    int large = freqcount.lastKey();
        
                    if (large == 2 * small) {
                        ans = Math.max(ans, len);
                    }
                }
            }
        } 
        return ans;
    }
}
