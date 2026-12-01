import java.util.*;

class Solution {
    public int solution(String[] user_id, String[] banned_id) { 
        String[][] group = new String[banned_id.length][user_id.length];
        
        for (int b = 0; b < banned_id.length; b++) {
            String bi = banned_id[b];
            
            for (int u = 0; u <  user_id.length; u++) {
                String ui = user_id[u];
                
                if (match(ui, bi)) {
                    group[b][u] = ui;
                }
            }
        }
        
        List<List<Integer>> list = new ArrayList<>();
        for (int r = 0; r < group.length; r++) {
            List<Integer> temp = new ArrayList<>();
            
            for (int c = 0; c < group[r].length; c++) {
                if (group[r][c] == null) continue;
                temp.add(c);
            }
            list.add(temp);
        }
        
        Set<Set<Integer>> result = new HashSet<>();
        dfs(0, list, new HashSet<>(), result);
        
        return result.size();
    }
    
    void dfs(int depth, List<List<Integer>> list, Set<Integer> picked, Set<Set<Integer>> result) {
        if (depth == list.size()) {
            result.add(new HashSet<>(picked));
            return;
        }
        
        for (int u : list.get(depth)) {
            if (picked.contains(u)) continue;
            picked.add(u);
            dfs(depth+1, list, picked, result);
            picked.remove(u);
        }
    }
    
    boolean match(String user, String ban) {
        if (user.length() != ban.length()) return false;
        
        for (int i = 0; i < ban.length(); i++) {
            if (ban.charAt(i) == '*') continue;
            
            if (user.charAt(i) != ban.charAt(i)) return false;
        }
        
        return true;
    }
}