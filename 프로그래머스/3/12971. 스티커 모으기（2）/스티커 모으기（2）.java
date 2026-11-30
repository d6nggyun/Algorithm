import java.util.*;

class Solution {
    public int solution(int sticker[]) {
        int len = sticker.length;
        if (len == 1) return sticker[0];
        
        int case1 = linear(sticker, 0, len - 2);
        int case2 = linear(sticker, 1, len - 1);
        
        return Math.max(case1, case2);
    }
    
    int linear(int[] s, int from, int to) {
        int len = to - from + 1;
        if (len == 1) return s[from];
        
        int[] dp = new int[len];
        dp[0] = s[from];
        dp[1] = Math.max(s[from], s[from + 1]);
        
        for (int i = 2; i < len; i++) {
            dp[i] = Math.max(s[from+i] + dp[i-2], dp[i-1]);
        }
        
        return dp[len - 1];
    }
}