import java.util.*;

class Solution {
    public int solution(int[] stones, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int answer = Integer.MAX_VALUE;
        
        for (int i = 0; i < stones.length; i++) {
            // 새로운 값보다 작거나 같은 이전 값들은 최대가 될 일 없음 -> 제거
            while (!dq.isEmpty() && stones[dq.peekLast()] <= stones[i]) {
                dq.pollLast();
            }
            dq.offerLast(i);
            
            // 슬라이딩 윈도우 밖의 값을 제거
            if (dq.peekFirst() <= i - k) dq.pollFirst();
            
            // 윈도우가 k칸이 채워졌으면 맨 앞이 최대값
            if (i >= k - 1) answer = Math.min(answer, stones[dq.peekFirst()]);
        }
        
        return answer;
    }
}