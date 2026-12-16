class Solution {
  public int answer (int[] nums){
    int n = nums.length;
       if(n == 0) return 0;
        int max = Integer.MIN_VALUE;
        int[] pre = new int[n];
        int[] suf = new int[n];
        pre[0] = nums[0];
        for(int i = 1; i < n; i++){
            pre[i] = pre[i - 1] * nums[i];
        }
        suf[n - 1] = nums[n - 1];
        for(int i = n - 2; i >= 0; i--){
            suf[i] = suf[i + 1] * nums[i];
        }
       for(int val : pre){
        max = Math.max(val, max);
       }
       for(int val : suf){
        max = Math.max(max, val);
       }
       return max;
  }

    public int maxProduct(int[] nums) {
        int n = nums.length;
             int max = Integer.MIN_VALUE;
             int pre = 0;
             for(int i = 0; i < n; i++){
                if(nums[i] == 0){
                    max = Math.max(max, 0);
                    max = Math.max(max, answer(Arrays.copyOfRange(nums, pre, i)));
                    pre = i + 1;
                }
             }
             max = Math.max(max, answer(Arrays.copyOfRange(nums,pre, n)));
             return max;
    }
}