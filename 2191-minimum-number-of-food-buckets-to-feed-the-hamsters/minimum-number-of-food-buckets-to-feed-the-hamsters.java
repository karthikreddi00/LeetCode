class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;
        int[] dp = new int[n];
        for(int i = 1; i < n - 1; i++){
            char ch = hamsters.charAt(i);
            if(ch == '.'){
                if(hamsters.charAt(i - 1) == 'H' && hamsters.charAt(i + 1) == 'H' && dp[i - 1] != -1 && dp[i + 1] != -1){
                    dp[i - 1] = -1;
                    dp[i + 1] = -1;
                    ans++;
                }
            }
        }
        for(int i = 0; i < n; i++){
            char ch = hamsters.charAt(i);
            if( i > 0 && ch == 'H' && dp[i] != -1 && hamsters.charAt(i - 1) == '.'){
                dp[i] = -1;
                ans++;
                continue;
            }
            if( i < n - 1 && ch == 'H' && dp[i] != -1 && hamsters.charAt(i + 1) == '.'){
                dp[i] = -1;
                ans++;
                continue;
            }
        }
        for(int i = 0; i < n; i++){
            char ch = hamsters.charAt(i);
            if(ch == 'H'){
                if(dp[i] == 0) return -1;
            }
        }
        return ans;
    }
}