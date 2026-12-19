class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> b[2] - a[2]); 
        for(int[] point : points) {
            heap.offer(new int[] {point[0], point[1], calc(point)});
            if(heap.size() > k) {
                heap.poll();
            }
        }
        int[][] res = new int[k][2];
        for(int i = 0; i < k; i++) {
            int[] poll = heap.poll();
            res[i][0] = poll[0];
            res[i][1] = poll[1];
        }
        return res;
    }
    private int calc(int[] point) {
        return (int) Math.pow(point[0], 2) + (int) Math.pow(point[1], 2);
    }
}
