class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>((x, y) -> y - x);
        for(int stone : stones) {
            heap.offer(stone);
        }
        while(heap.size() > 1) {
            int f = heap.poll();
            int s = heap.poll();
            if(f > s) heap.offer(f - s);
        }
        return heap.size() > 0 ? heap.peek() : 0;
    }
}
