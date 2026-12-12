class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minh = new PriorityQueue<Integer>();
        for (int i=0; i<nums.length; i++){
            minh.offer(nums[i]);
            if (minh.size()>k){
                minh.poll();
            }
        }

        return minh.peek();
    }
}
