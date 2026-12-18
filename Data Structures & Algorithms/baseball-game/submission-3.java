class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        for(String op : operations) {
            if(op.equals("+")) {
                int x = stack.pop();
                int y = stack.pop();
                stack.push(y);
                stack.push(x);
                stack.push(x + y);
            } else if(op.equals("C")) {
                stack.pop();
            } else if(op.equals("D")) {
                int x = stack.pop();
                stack.push(x);
                stack.push(x * 2);
            } else {
                stack.push(Integer.parseInt(op));
            }
        }
        int res = 0;
        for(Integer v : stack) {
            res += v;
        }
        return res;
    }
}