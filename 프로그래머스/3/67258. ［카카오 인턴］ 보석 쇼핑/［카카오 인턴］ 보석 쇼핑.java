import java.util.*;

class Solution {
    public int[] solution(String[] gems) {
        int cnt = new HashSet<>(Arrays.asList(gems)).size();
        Map<String, Integer> map = new HashMap<>();
        
        int left = 0;
        int bestLen = Integer.MAX_VALUE;
        int bestL = 0; int bestR = 0;
        
        for (int right = 0; right < gems.length; right++) {
            map.put(gems[right], map.getOrDefault(gems[right], 0)+1);
            
            while (map.size() == cnt) {
                if (right - left - 1 < bestLen) {
                    bestLen = right - left - 1;
                    bestL = left;
                    bestR = right;
                }
                
                String g = gems[left];
                map.put(g, map.get(g)-1);
                if (map.get(g) == 0) map.remove(g);
                
                left++;
            }
        }
        
        return new int[]{bestL+1, bestR+1};
    }
}