class Solution {
    static class pair{
        int val;
        int i;
        pair(int val, int i){
            this.val = val;
            this.i = i;
        }
    }
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations[0].length;
        pair[] dp = new pair[1000000 + 1];
        for(int i = 0; i < n; i++){
            dp[nums[i]] = new pair(nums[i], i); 
        }
        for(int[] val : operations){
            dp[val[1]] = new pair(val[1],dp[val[0]].i);
            dp[val[0]] = null;
        }
        ArrayList<pair> list = new ArrayList<>();
        for(int i = 0; i < dp.length; i++){
            if(dp[i] != null) {
                list.add(dp[i]);
            }
        }
        Collections.sort(list, (a, b) -> Integer.compare(a.i, b.i));
        int[] ans = new int[n];
        for(int i = 0; i < n; i++){
               ans[i] = list.get(i).val;
        }
        return ans;
    }
}