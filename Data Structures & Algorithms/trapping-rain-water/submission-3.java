//Stack
class Solution {
    public int trap(int[] height) {
        Stack<Integer> stack = new Stack<>();
        int N = height.length;
        int res = 0;
        for (int i = 0; i < N; i++) {
            while (!stack.isEmpty() && height[i] >= height[stack.peek()]) {
                int m = height[stack.pop()];
                if (!stack.isEmpty()) {
                    res += (Math.min(height[stack.peek()], height[i]) - m) * (i - stack.peek() - 1);
                }
            }
            stack.push(i);
        }
        return res;
    }
}

//Prefix + Suffix
class SolutionA {
    public int trap(int[] height) {
        int N = height.length;
        int[] sufMax = new int[N];
        sufMax[N - 1] = height[N - 1];
        for (int i = N - 2; i >= 0; i--) {
            sufMax[i] = Math.max(height[i], sufMax[i + 1]);
        }
        int preMax = 0;
        int tot = 0;
        for(int i = 0; i < N; i++) {
            preMax = Math.max(preMax, height[i]);
            tot += Math.min(preMax, sufMax[i]) - height[i];
        }
        return tot;
    }
}
