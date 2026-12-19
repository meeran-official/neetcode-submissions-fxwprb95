class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>(
            (a, b) -> Integer.compare(calc(b), calc(a))
        ); 
        for(int[] point : points) {
            heap.offer(point);
            if(heap.size() > k) {
                heap.poll();
            }
        }
        int[][] res = new int[k][2];
        int i = 0;
        while(!heap.isEmpty()) {
            res[i++] = heap.poll();
        }
        return res;
    }
    private int calc(int[] point) {
        return (int) Math.pow(point[0], 2) + (int) Math.pow(point[1], 2);
    }
}
