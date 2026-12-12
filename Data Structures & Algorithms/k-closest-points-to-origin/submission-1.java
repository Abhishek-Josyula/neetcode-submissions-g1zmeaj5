class Solution {

    class MyComparator implements Comparator<int[]>{
        @Override
        public int compare(int[] obj1, int[] obj2) {
            return ((obj1[0]*obj1[0] + obj1[1]*obj1[1]) - (obj2[0]*obj2[0] + obj2[1]*obj2[1]));
        }
    } 

    public int[][] kClosest(int[][] points, int k) {
        MyComparator comparer = new MyComparator();
        PriorityQueue<int[]> minh = new PriorityQueue<int[]>(comparer);
        int[][] mink = new int[k][2];
        for (int i=0; i<points.length; i++){
            minh.offer(points[i]);
        }

        for (int i=0; i<k; i++){
            mink[i] = minh.poll();
        }

        return mink;
    }
}
