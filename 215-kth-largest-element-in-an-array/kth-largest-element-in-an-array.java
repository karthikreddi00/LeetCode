class Solution {
    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int val : nums){
            min = Math.min(min, val);
            max = Math.max(max, val);
        }
        int [] fre = new int[max - min + 1];
        for(int val : nums){
            fre[val - min]++;
        }
        for(int i = fre.length - 1; i >= 0; i--){
            k -= fre[i];
            if(k <= 0){
                return i + min;
            }
        }
        return -1;
    }
}