class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>((x, y) -> y - x);
        for(int stone : stones) {
            heap.offer(stone);
        }
        while(heap.size() > 1) {
            int x = Math.abs(heap.poll() - heap.poll());
            if(x > 0) heap.offer(x);
        }
        return heap.size() > 0 ? heap.peek() : 0;
    }
}
