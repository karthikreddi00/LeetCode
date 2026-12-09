class Solution {

    public boolean check(String s, Map<Character, HashSet<Character>> map, String sub, int n){
         for(int i = 0; i < n; i++){
            char l = s.charAt(i);
            char r = sub.charAt(i);
            if(l == r) continue;
            else {
                if(map.containsKey(r)){
                          if(!map.get(r).contains(l)) return false; 
                }else {
                    return false;
                }
         }
       }
         return true;
    }
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        Map<Character, HashSet<Character>> map = new HashMap<>();
        for(char[] ch: mappings){
            map.putIfAbsent(ch[0], new HashSet<>());
            map.get(ch[0]).add(ch[1]);
        }
        for(int i = 0; i <= n - m; i++){
            char l = s.charAt(i);
            char r = s.charAt(i + m - 1);
            boolean ans = false;
            if((l == sub.charAt(0) || (map.containsKey(sub.charAt(0)) && map.get(sub.charAt(0)).contains(l))) && 
            (r == sub.charAt(m - 1) || (map.containsKey(sub.charAt(m - 1)) && map.get(sub.charAt(m - 1)).contains(r)))){
                 ans = check(s.substring(i, i + m), map, sub, m);
            }
            if(ans) return true;
        }
        return false;
    }
}