import java.util.*;

class Solution {
    public int[] solution(int n, int[][] roads, int[] sources, int destination) {
        int[] answer = new int[sources.length];
        int s = 0;
        
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int[] r : roads) {
            List<Integer> list1 = map.getOrDefault(r[0], new ArrayList<>());
            if (list1.contains(r[1])) continue;
            list1.add(r[1]);
            map.put(r[0], list1);
            
            List<Integer> list2 = map.getOrDefault(r[1], new ArrayList<>());
            if (list2.contains(r[0])) continue;
            list2.add(r[0]);
            map.put(r[1], list2);
        }
        
        for (int i = 0; i < sources.length; i++) {
            s = sources[i];
            
            // [현재 위치, 거리]
            Queue<int[]> que = new ArrayDeque<>();
            boolean[] visit = new boolean[n+1];
            boolean can = false;
            
            que.offer(new int[]{s, 0});
            visit[s] = true;
            
            while (!que.isEmpty()) {
                int[] cur = que.poll();
                int pos = cur[0];
                int dist = cur[1];
                
                // 도달
                if (pos == destination) {
                    answer[i] = dist;
                    can = true;
                    break;
                }
                
                // 다음 경로
                List<Integer> list = map.getOrDefault(pos, new ArrayList<>());
                if (list.isEmpty()) continue;
                
                for (int l : list) {
                    if (visit[l]) continue;
                    
                    visit[l] = true;
                    que.offer(new int[]{l, dist+1});
                }
            }
            
            // 끝까지 도달 못했다면
            if (!can) {
                answer[i] = -1;
            }
        }
        
        return answer;
    }
}