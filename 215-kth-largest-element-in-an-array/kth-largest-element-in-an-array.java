class Solution {
    public int findKthLargest(int[] nums, int k) {
     PriorityQueue<Integer> p = new PriorityQueue<>(Collections.reverseOrder());
     for(int val : nums){
        p.add(val);
     }
     while(k-- >= 2){
      p.poll();
     }
     return p.poll();
    }
}