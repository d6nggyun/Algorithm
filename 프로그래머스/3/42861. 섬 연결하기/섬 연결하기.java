import java.util.*;

class Solution {
    public int solution(int n, int[][] costs) {
        int answer = 0;
        
        // 비용을 기준으로 다리를 정렬
        Arrays.sort(costs, (a, b) -> a[2] - b[2]);
        
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        
        int cnt = 0;
        // 값싼 다리부터 건설
        // 건설 시, 이미 두 지점을 오갈 수 있다면 패스
        for (int[] c : costs) {
            int a = c[0];
            int b = c[1];
            int dist = c[2];
            
            if (find(a, parent) == find(b, parent)) continue;
            
            answer += dist;
            union(a, b, parent);
            cnt++;
            
            if (cnt == n - 1) return answer;
        }
        
        return answer;
    }
    
    int find(int x, int[] parent) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x], parent);
    }
    
    void union(int a, int b, int[] parent) {
        parent[find(a, parent)] = find(b, parent);
    }
}