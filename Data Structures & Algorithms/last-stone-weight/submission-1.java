class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxh = new PriorityQueue(Collections.reverseOrder());

        for (int i=0; i<stones.length; i++){
            maxh.offer(stones[i]);
        }

        while(maxh.size()>1){
            int a = maxh.poll();
            int b = maxh.poll();
            maxh.offer(a-b);
        }

        return maxh.poll();
    }
}
